import { prisma } from "../db";
import { HttpError, NotFoundError } from "../error";
import type { Request, Response, NextFunction } from "express";
import { Prisma } from "../generated/prisma/client";
import { assert } from "superstruct";
import {
    BookCreationData,
    BookUpdateData,
    BookQueryData
} from "../validation/book";

export async function update_one(req: Request, res: Response) {
    assert(req.body, BookUpdateData);
    try {
        const updateBook = await prisma.book.update({
            where: { id: Number(req.params.book_id) },
            data: req.body
        });
        res.status(205).json(updateBook);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Book not found");
        }
        throw err; // entre dans le middleware qui gère l'erreur err
    }
}

export async function delete_one(req: Request, res: Response) {
    try {
        const deleteBook = await prisma.book.delete({
            where: { id: Number(req.params.book_id) }
        });
        res.status(204).json(deleteBook);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Book not found");
        }
        throw err; // entre dans le middleware qui gère l'erreur err
    }
}

export async function get_all(req: Request, res: Response) {
    assert(req.query, BookQueryData);

    const filter: Prisma.BookWhereInput = {};
    if (req.query.title) {
        filter.title = { contains: String(req.query.title) };
    }

    const assoc: Prisma.BookInclude = {};
    if (req.query.include) {
        assoc.author = {
            select: { id: true, firstname: true, lastname: true }
        };
    }

    const bookTotalCount = await prisma.book.count({
        where: filter
    });

    let skipCount: number = 0;
    if (req.query.skip) {
        skipCount = Number(req.query.skip);
    }

    let takeCount: number = bookTotalCount;
    if (req.query.take) {
        takeCount = Number(req.query.take);
    }

    const books = await prisma.book.findMany({
        skip: skipCount,
        take: takeCount,
        where: filter,
        include: assoc,
        orderBy: {
            title: "asc"
        }
    });

    res.set("X-Total-Count", `${bookTotalCount}`);
    res.json(books);
}

export async function get_one(req: Request, res: Response, next: NextFunction) {
    try {
        const book_by_id = await prisma.book.findUnique({
            where: { id: Number(req.params.book_id) }
        });
        if (book_by_id) {
            res.json(book_by_id);
            return;
        }
        throw new HttpError("Book not found", 404);
    } catch (err) {
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}

export async function get_all_of_author(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        assert(req.query, BookQueryData);
        // Vérifier si l'auteur existe
        const authorExists = await prisma.author.findUnique({
            where: { id: Number(req.params.author_id) }
        });
        if (!authorExists) {
            throw new HttpError("Author not found", 404);
        }

        // Récupérer les livres filtrés et triés
        const filter: Prisma.BookWhereInput = {
            authorId: Number(req.params.author_id)
        };
        if (req.query.title) {
            filter.title = { contains: String(req.query.title) };
        }

        const bookTotalCount = await prisma.book.count({
            where: filter
        });

        let skipCount: number = 0;
        if (req.query.skip) {
            skipCount = Number(req.query.skip);
        }

        let takeCount: number = bookTotalCount;
        if (req.query.take) {
            takeCount = Number(req.query.take);
        }

        const books = await prisma.book.findMany({
            skip: skipCount,
            take: takeCount,
            where: filter,
            orderBy: {
                title: "asc"
            }
        });

        res.set("X-Total-Count", `${bookTotalCount}`);
        res.json(books);
    } catch (err) {
        next(err);
    }
}

export async function create_one_of_author(req: Request, res: Response) {
    assert(req.body, BookCreationData);
    try {
        const createBook = await prisma.book.create({
            data: {
                ...req.body, // opérateur de spread des propriétés de req.body dans l'objet data
                // authorId: Number(req.params.author_id), ou :
                author: {
                    connect: { id: Number(req.params.author_id) }
                }
            }
        });
        res.status(201).json(createBook);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Author not found");
        }
        throw err;
    }
}
