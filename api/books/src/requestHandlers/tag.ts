import { prisma } from "../db";
import { HttpError, NotFoundError } from "../error";
import type { Request, Response, NextFunction } from "express";
import { Prisma } from "../generated/prisma/client";
import { assert, date } from "superstruct";
import { TagCreationData, TagUpdateData } from "../validation/tag";

export async function create_one(req: Request, res: Response) {
    assert(req.body, TagCreationData);
    const createTag = await prisma.tag.create({ data: req.body });
    res.status(201).json(createTag);
}

export async function update_one(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        assert(req.body, TagUpdateData);
        const updateTag = await prisma.tag.update({
            where: { id: Number(req.params.tag_id) },
            data: req.body
        });
        res.status(205).json(updateTag);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Tag not found");
        }
        next(err); // sinon entre dans le middleware qui gère l'erreur err
    }
}

export async function delete_one(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        const deleteTag = await prisma.tag.delete({
            where: { id: Number(req.params.tag_id) }
        });
        res.status(204).end();
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Tag not found");
        }
        next(err); // sinon entre dans le middleware qui gère l'erreur err
    }
}

export async function get_all(req: Request, res: Response) {
    const tags = await prisma.tag.findMany();
    res.json(tags);
}

export async function get_one(req: Request, res: Response, next: NextFunction) {
    try {
        const tag_by_id = await prisma.tag.findUnique({
            where: { id: Number(req.params.tag_id) }
        });
        if (tag_by_id) {
            res.json(tag_by_id);
            return;
        }
        throw new HttpError("Tag not found", 404);
    } catch (err) {
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}

export async function get_all_of_book(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        const book_by_id = await prisma.book.findUnique({
            where: { id: Number(req.params.book_id) },
            include: { tags: true }
        });
        if (book_by_id) {
            res.json(book_by_id.tags);
            return;
        }
        throw new HttpError("Book not found", 404);
    } catch (err) {
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}

export async function connect_one_to_book(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        await prisma.book.update({
            where: { id: Number(req.params.book_id) },
            data: {
                tags: {
                    connect: { id: Number(req.params.tag_id) }
                }
            }
        });
        res.status(204).end();
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Tag not found");
        }
        next(err); // sinon entre dans le middleware qui gère l'erreur err
    }
}

export async function disconnect_one_from_book(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        await prisma.book.update({
            where: { id: Number(req.params.book_id) },
            data: {
                tags: {
                    disconnect: { id: Number(req.params.tag_id) }
                }
            }
        });
        res.status(204).end();
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Tag or Book not found");
        }
        next(err); // sinon entre dans le middleware qui gère l'erreur err
    }
}
