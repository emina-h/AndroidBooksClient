import { prisma } from "../db";
import { HttpError, NotFoundError, ConstraitViolationError } from "../error";
import type { Request, Response, NextFunction } from "express";
import { Prisma } from "../generated/prisma/client";
import { assert, date, StructError } from "superstruct";
import { UserCreationData, UserAuthData } from "../validation/user";
import { compare, hash, genSalt } from "bcryptjs";
import { sign } from "jsonwebtoken";
import { expressjwt, type Request as AuthRequest } from "express-jwt";

export const auth_client = [
    expressjwt({
        secret: process.env.JWT_SECRET as string,
        algorithms: ["HS256"]
    }),
    async (req: AuthRequest, res: Response, next: NextFunction) => {
        const user = await prisma.user.findUnique({
            where: { id: Number(req.auth?.id) }
        });
        if (user) {
            req.auth = user;
            next();
        } else {
            res.status(401).send("Invalid token");
        }
    }
];

export async function signup(req: Request, res: Response, next: NextFunction) {
    assert(req.body, UserCreationData);

    let hashedPassword;
    try {
        const salt = await genSalt();
        hashedPassword = await hash(req.body.password, salt);
    } catch (error) {
        console.error("Erreur lors du hachage du mot de passe :", error);
        throw error;
    }

    try {
        const createUser = await prisma.user.create({
            data: {
                email: req.body.email,
                username: req.body.username,
                password: hashedPassword
            }
        });

        // filter user pour ne pas retourner le mdp
        const filtered = await prisma.user.findUnique({
            where: { email: req.body.email },
            omit: { password: true }
        });
        res.status(201).json(filtered);
        return filtered;
    } catch (err) {
        if (
            err instanceof Prisma.PrismaClientKnownRequestError &&
            err.code == "P2002"
        ) {
            throw new ConstraitViolationError(
                "l'email ou le username existe déjà."
            );
        }
        next(err); // entre dans le middleware qui gère l'erreur err
    }
}

export async function signin(req: Request, res: Response, next: NextFunction) {
    // comparer le mdp fourni par l'utilisateur avec le mdp hashé stocké
    // il faut avoir fourni dans le body de la requête :
    // le mot de passe
    // l'email ou le username
    assert(req.body, UserAuthData);

    // on récupère le mdp hashé qui correspond au mail ou au username
    try {
        const user = await prisma.user.findUnique({
            where: { email: req.body.email }
        });
        if (user && (await compare(req.body.password, user.password))) {
            // le couple email/pasword est correct, on génère un token d'auth
            const secret = process.env.JWT_SECRET;
            if (!secret)
                throw new Error("la variable secrète n'est pas chargée");
            const token = sign({ id: user.id }, secret);

            res.json({ "signed in": token });

            // filter user pour ne pas retourner le mdp
            const filtered = await prisma.user.findUnique({
                where: { email: req.body.email },
                omit: { password: true }
            });
            return { filtered, token };
        }
        throw new NotFoundError("Incorrect email or password");
    } catch {
        next();
    }
}
