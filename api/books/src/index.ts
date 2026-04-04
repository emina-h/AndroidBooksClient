/*****************************************************************************
 **************************** 'EXPRESS' APPLICATION ***************************
 ******************************************************************************
 */

import express from "express";
import type { Request, Response, NextFunction } from "express";
import { prisma } from "./db";
import { HttpError, NotFoundError } from "./error";
import * as author from "./requestHandlers/author";
import * as book from "./requestHandlers/book";
import * as tag from "./requestHandlers/tag";
import * as user from "./requestHandlers/user";
import * as comment from "./requestHandlers/comment";
import * as rating from "./requestHandlers/rating";
import {
    StructError,
    object,
    optional,
    refine,
    string,
    assert
} from "superstruct";
import { isInt } from "validator";
import cors from 'cors';


//////////////////// INIT ////////////

console.log("Hello via Bun!");

const app = express();
const port = 3000;
const client = prisma;
export const ReqParams = object({
    author_id: optional(refine(string(), "int", (value) => isInt(value))),
    book_id: optional(refine(string(), "int", (value) => isInt(value))),
    tag_id: optional(refine(string(), "int", (value) => isInt(value))),
    comment_id: optional(refine(string(), "int", (value) => isInt(value))),
    rating_id: optional(refine(string(), "int", (value) => isInt(value)))
});

interface CustomRequest extends Request {
    request_duration: number;
}

app.listen(port, () => {
    console.log(`App listening on port ${port}`);
});

//////////////////// MIDDLEWARES INTERMEDIAIRES ////////////
app.use(cors());

app.use((req: Request, res: Response, next: NextFunction) => {
  res.header('Access-Control-Expose-Headers', 'X-Total-Count');
  next();
});

// ajoute les données JSON renseignée par le user à req.body
app.use(express.json());

// valide les paramètres
const validateParams = (req: Request, res: Response, next: NextFunction) => {
    assert(req.params, ReqParams);
    next();
};

//////////////////// MIDDLESWARES GESTION DES ROUTES ////////////

app.route("/authors/:author_id")
    .all(validateParams)
    .get(author.get_one)
    .patch(author.update_one)
    .delete(author.delete_one);

app.route("/books/:book_id")
    .all(validateParams)
    .get(book.get_one)
    .patch(book.update_one)
    .delete(book.delete_one);

app.route("/authors/:author_id/books")
    .all(validateParams)
    .get(book.get_all_of_author)
    .post(book.create_one_of_author);

app.route("/authors")
    .all(validateParams)
    .get(author.get_all)
    .post(author.create_one);

app.route("/books").all(validateParams).get(book.get_all);

app.route("/tags/:tag_id")
    .all(validateParams)
    .get(tag.get_one)
    .patch(tag.update_one)
    .delete(tag.delete_one);

app.route("/tags").all(validateParams).get(tag.get_all).post(tag.create_one);

app.route("/books/:book_id/tags").all(validateParams).get(tag.get_all_of_book);

app.route("/books/:book_id/tags/:tag_id")
    .all(validateParams)
    .post(tag.connect_one_to_book)
    .delete(tag.disconnect_one_from_book);

app.route("/signup").all(validateParams).post(user.signup);

app.route("/signin").all(validateParams).post(user.signin);

app.route("/books/:book_id/comments")
    .all(validateParams)
    .get(comment.get_all_of_book)
    .post(user.auth_client, comment.create_one_of_book);

app.route("/comments/:comment_id")
    .all(validateParams)
    .patch(user.auth_client, comment.update_one)
    .delete(user.auth_client, comment.delete_one);

app.route("/books/:book_id/ratings")
    .all(validateParams)
    .get(rating.get_all_of_book)
    .post(user.auth_client, rating.create_one_of_book);

app.route("/ratings/:rating_id")
    .all(validateParams)
    .patch(user.auth_client, rating.update_one)
    .delete(user.auth_client, rating.delete_one);

app.route("/books/:book_id/ratings/average")
    .all(validateParams)
    .get(rating.get_average_of_book);

//ne fonctionne pas
app.get(`/test/:param`, async (req: Request, res: Response) => {
    const delai = Number(req.params.param); // cast

    const custom_req = req as CustomRequest;
    const starttime = Date.now();

    custom_req.request_duration = Date.now() - starttime;
    res.send({ request_duration: `${custom_req.request_duration}` });
});

app.get("/", (req: Request, res: Response) => {
    res.send(`Hello World!`);
});

//////////////////// MIDDLEWARES GESTION ERREURS ////////////

app.use((err: HttpError, req: Request, res: Response, next: NextFunction) => {
    if (err instanceof StructError) {
        err.status = 400;
        err.message = `Bad value for field ${err.key}`;
    }
    res.status(err.status ?? 500).send(err.message);
});
