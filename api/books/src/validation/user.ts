import { password } from "bun";
import { object, string, size, refine, optional } from "superstruct";
import { isEmail } from "validator";

export const UserCreationData = object({
    email: refine(string(), "email", (email) => isEmail(email)),
    password: size(string(), 8, 50),
    username: size(string(), 1, 50)
});

export const UserAuthData = object({
    username: optional(size(string(), 1, 50)),
    email: optional(refine(string(), "email", (email) => isEmail(email))),
    password: size(string(), 1, 50)
});
