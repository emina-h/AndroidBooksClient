import { object, string, size, integer, optional, enums } from "superstruct";

export const AuthorCreationData = object({
    firstname: size(string(), 1, 50),
    lastname: size(string(), 1, 50)
});

export const AuthorUpdateData = object({
    firstname: optional(size(string(), 1, 50)),
    lastname: optional(size(string(), 1, 50)),
    id: optional(integer())
});

export const AuthorQueryData = object({
    lastname: optional(size(string(), 1, 50)),
    include: optional(enums(["books"])),
    hasBooks: optional(enums(["true"])),
    skip: optional(string()),
    take: optional(string())
});
