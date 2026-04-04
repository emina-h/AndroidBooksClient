import { prisma } from "../db";
import { HttpError, NotFoundError } from "../error";
import type { Request, Response, NextFunction } from "express";
import { Prisma } from "../generated/prisma/client";
import { assert, date, StructError } from "superstruct";
import type { Request as AuthRequest } from "express-jwt";
import { CommentCreationData } from "../validation/comment";

export async function get_all_of_book(
    req: Request,
    res: Response,
    next: NextFunction
) {
    try {
        // Vérifier si le livre existe
        const bookExists = await prisma.book.findUnique({
            where: { id: Number(req.params.book_id) }
        });
        if (!bookExists) {
            throw new NotFoundError("Book not found");
        }

        // Récupérer les commentaires
        const comments = await prisma.comment.findMany({
            where: { bookId: Number(req.params.book_id) }
        });

        res.json(comments);
    } catch (err) {
        next(err);
    }
}

export async function create_one_of_book(
    req: AuthRequest,
    res: Response,
    next: NextFunction
) {
    try {
        assert(req.body, CommentCreationData);

        // Vérifier que l'utilisateur est authentifié et que req.auth contient bien l'utilisateur
        if (!req.auth || req.auth.id === undefined) {
            return res.status(401).send("No user associated with the token");
        }

        // Créer le commentaire dans la base de données
        const newComment = await prisma.comment.create({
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

        res.status(201).json(newComment);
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
        assert(req.body, CommentCreationData);
        
        // Vérifier que l'utilisateur est authentifié et que req.auth contient bien l'utilisateur
        if (!req.auth || req.auth.id === undefined) {
            return res.status(401).send("No user associated with the token");
        }
        const updateComment = await prisma.comment.update({
            where: { id: Number(req.params.comment_id) },
            data: req.body
        });
        res.status(205).json(updateComment);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Comment not found");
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
        const deleteComment = await prisma.comment.delete({
            where: { id: Number(req.params.author_id) }
        });
        res.status(204).json(deleteComment);
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2025"
        ) {
            throw new NotFoundError("Comment not found");
        }
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}
