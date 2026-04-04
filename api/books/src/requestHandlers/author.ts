import { prisma } from "../db";
import { HttpError, NotFoundError } from "../error";
import type { Request, Response, NextFunction } from "express";
import { Prisma } from "../generated/prisma/client";
import { assert } from "superstruct";
import {
    AuthorCreationData,
    AuthorUpdateData,
    AuthorQueryData
} from "../validation/author";

export async function create_one(req: Request, res: Response) {
    assert(req.body, AuthorCreationData);
    const createAuthor = await prisma.author.create({ data: req.body });
    res.status(201).json(createAuthor);
}

export async function update_one(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        assert(req.body, AuthorUpdateData);
        const updateAuthor = await prisma.author.update({
            where: { id: Number(req.params.author_id) },
            data: req.body
        });
        res.status(205).json(updateAuthor);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Author not found");
        }
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}

export async function delete_one(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        const deleteAuthor = await prisma.author.delete({
            where: { id: Number(req.params.author_id) }
        });
        res.status(204).json(deleteAuthor);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Author not found");
        }
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}

export async function get_all(req: Request, res: Response) {
    assert(req.query, AuthorQueryData);

    const filter: Prisma.AuthorWhereInput = {};
    if (req.query.lastname) {
        filter.lastname = { contains: String(req.query.lastname) };
    }
    if (req.query.hasBooks) {
        filter.books = { some: {} };
    }

    const assoc: Prisma.AuthorInclude = {};
    if (req.query.include) {
        assoc.books = {
            select: { id: true, title: true },
            orderBy: { title: "asc" }
        };
    }

    const authorTotalCount = await prisma.author.count({
        where: filter
    });

    let skipCount: number = 0;
    if (req.query.skip) {
        skipCount = Number(req.query.skip);
    }

    let takeCount: number = authorTotalCount;
    if (req.query.take) {
        takeCount = Number(req.query.take);
    }

    const authors = await prisma.author.findMany({
        skip: skipCount,
        take: takeCount,
        where: filter,
        include: assoc,
        orderBy: {
            lastname: "asc"
        }
    });

    res.set("X-Total-Count", `${authorTotalCount}`);
    res.json(authors);
}

export async function get_one(req: Request, res: Response, next: NextFunction) {
    try {
        const author_by_id = await prisma.author.findUnique({
            where: { id: Number(req.params.author_id) }
        });
        if (author_by_id) {
            res.json(author_by_id);
            return;
        }
        throw new HttpError("Author not found", 404);
    } catch (err) {
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}
