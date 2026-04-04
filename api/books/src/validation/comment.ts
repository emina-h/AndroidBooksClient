import { object, string, size } from "superstruct";

export const CommentCreationData = object({
    content: size(string(), 1, 50)
});
