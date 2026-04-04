import { prisma } from "../db";
import { HttpError, NotFoundError } from "../error";
import type { Request, Response, NextFunction } from "express";
import { Prisma } from "../generated/prisma/client";
import { assert } from "superstruct";
import { RatingCreationData } from "../validation/rating";
import type { Request as AuthRequest } from "express-jwt";

export async function get_all_of_book(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        const book_by_id = await prisma.book.findUnique({
            where: { id: Number(req.params.book_id) },
            include: { ratings: true }
        });
        if (book_by_id) {
            res.json(book_by_id.ratings);
            return;
        }
        throw new HttpError("Book not found", 404);
    } catch (err) {
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}

export async function create_one_of_book(
    req: AuthRequest,
    res: Response,
    next: NextFunction
) {
    try {
        assert(req.body, RatingCreationData);

        // Vérifier que l'utilisateur est authentifié et que req.auth contient bien l'utilisateur
        if (!req.auth || req.auth.id === undefined) {
            return res.status(401).send("No user associated with the token");
        }

        // Créer le commentaire dans la base de données
        const newRating = await prisma.rating.create({
            data: {
                ...req.body,
                user: {
                    connect: { id: Number(req.auth.id) }
                },
                book: {
                    connect: { id: Number(req.params.book_id) }
                }
            }
        });

        res.status(201).json(newRating);
    } catch (error) {
        console.error("Erreur lors de la création du commentaire :", error);
        if (
            error instanceof Prisma.PrismaClientKnownRequestError &&
            error.code == "P2025"
        ) {
            throw new NotFoundError("Book not found");
        }
        next(error);
    }
}

export async function update_one(
    req: AuthRequest,
    res: Response,
    next: NextFunction
) {
    try {
        // Vérifier que l'utilisateur est authentifié et que req.auth contient bien l'utilisateur
        if (!req.auth || req.auth.id === undefined) {
            return res.status(401).send("No user associated with the token");
        }
        assert(req.body, RatingCreationData);
        const updateRating = await prisma.rating.update({
            where: { id: Number(req.params.rating_id) },
            data: req.body
        });
        res.status(205).json(updateRating);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Rating not found");
        }
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}

export async function delete_one(
    req: AuthRequest,
    res: Response,
    next: NextFunction
) {
    try {
        // Vérifier que l'utilisateur est authentifié et que req.auth contient bien l'utilisateur
        if (!req.auth || req.auth.id === undefined) {
            return res.status(401).send("No user associated with the token");
        }
        const deleteRating = await prisma.rating.delete({
            where: { id: Number(req.params.rating_id) }
        });
        res.status(204).json(deleteRating);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Rating not found");
        }
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}

export async function get_average_of_book(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        const bookExists = await prisma.book.findUnique({
            where: { id: Number(req.params.book_id) }
        });
        if (!bookExists) {
            throw new HttpError("Book not found", 404);
        }

        const averageRating = await prisma.rating.aggregate({
            _avg: { value: true },
            where: { bookId: Number(req.params.book_id) }
        });

        res.send(averageRating._avg.value);
    } catch (err) {
        next(err);
    }
}
