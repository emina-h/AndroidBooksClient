import { object, string, size, integer, optional, enums } from "superstruct";

export const BookCreationData = object({
    title: size(string(), 1, 50),
    publication_year: optional(integer())
});

export const BookUpdateData = object({
    title: optional(size(string(), 1, 50)),
    authorId: optional(integer()),
    publication_year: optional(integer())
});

export const BookQueryData = object({
    title: optional(size(string(), 1, 50)),
    include: optional(enums(["authors"])),
    skip: optional(string()),
    take: optional(string())
});
