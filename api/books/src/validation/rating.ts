import { object, string, size, integer, refine } from "superstruct";

export const RatingCreationData = object({
    value: refine(
        integer(),
        "zero_to_five",
        (value) => 0 <= value && value <= 5
    )
});
