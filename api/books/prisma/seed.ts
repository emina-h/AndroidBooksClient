import { PrismaClient } from "../src/generated/prisma/client";
import { PrismaLibSql } from "@prisma/adapter-libsql";

const adapter = new PrismaLibSql({
    url: process.env.DATABASE_URL || ""
});
const prisma = new PrismaClient({ adapter });

async function main() {
    // --- 1. Création des Tags ---
    const tagNames = [
        "fantasy", "classic", "mythology", "horror", "cosmic horror",
        "young adult", "drama", "dystopia", "satire", "mystery",
        "epic", "sci-fi", "humor", "thriller"
    ];

    for (const name of tagNames) {
        await prisma.tag.upsert({
            where: { name },
            update: {},
            create: { name }
        });
    }
    console.log(`✅ ${tagNames.length} tags créés ou récupérés.`);

    // --- 2. Création des Utilisateurs ---
    const user1 = await prisma.user.upsert({
        where: { email: "alice@example.com" },
        create: {
            email: "alice@example.com",
            password: "$2a$12$pRJ4yjRQKZvPMnUvPTMwnOP39y3GFaWe20H0t7.6lKQAwpVJCBu/a",
            username: "alice_reads"
        },
        update: {
            password: "$2a$12$pRJ4yjRQKZvPMnUvPTMwnOP39y3GFaWe20H0t7.6lKQAwpVJCBu/a",
            username: "alice_reads"
        }
    });

    const user2 = await prisma.user.upsert({
        where: { email: "bob@example.com" },
        create: {
            email: "bob@example.com",
            password: "$2a$12$YV5UOzT6iG9goDf260cQ3OBybmxkLm1/SwZmc2bXf4HkRNGbcm/lW",
            username: "bob_reviews"
        },
        update: {
            password: "$2a$12$YV5UOzT6iG9goDf260cQ3OBybmxkLm1/SwZmc2bXf4HkRNGbcm/lW",
            username: "bob_reviews"
        }
    });

    const userId1: number = user1.id;
    const userId2: number = user2.id;
    console.log("✅ Utilisateurs créés ou récupérés.");

    // --- 3. Fonctions utilitaires ---

    const createBookWithTags = (title: string, year: number | null, names: string[]) => ({
        title,
        publication_year: year,
        tags: {
            connect: names.map(name => ({ name }))
        }
    });

    const createBookWithoutTags = (title: string, year: number | null) => ({
        title,
        publication_year: year,
        tags: { connect: [] as { name: string }[] }
    });

    const ensureAuthor = async (firstname: string, lastname: string) => {
        const existing = await prisma.author.findFirst({ where: { firstname, lastname } });
        if (existing) {
            console.log(`ℹ️  Auteur ${firstname} ${lastname} existe déjà.`);
            return existing;
        }
        const created = await prisma.author.create({ data: { firstname, lastname } });
        console.log(`✅ Auteur ${firstname} ${lastname} créé.`);
        return created;
    };

    const ensureAuthorBooks = async (
        authorId: number,
        booksData: ReturnType<typeof createBookWithTags>[],
        authorName: string
    ) => {
        const author = await prisma.author.findFirst({
            where: { id: authorId },
            include: { books: true }
        });

        if (!author?.books || author.books.length === 0) {
            await prisma.author.update({
                where: { id: authorId },
                data: { books: { create: booksData } }
            });
            console.log(`✅ ${booksData.length} livres ajoutés à ${authorName}.`);
        } else {
            console.log(`ℹ️  ${authorName} a déjà des livres. Ignoré.`);
        }
    };

    // --- 4. Création des Auteurs et Livres ---

    await ensureAuthor("Jane", "Austen");

    const tolkien = await ensureAuthor("J. R. R.", "Tolkien");
    await ensureAuthorBooks(tolkien.id, [
        createBookWithTags("The Lord of the Rings", 1954, ["fantasy", "classic"]),
        createBookWithoutTags("The Hobbit", 1937),
        createBookWithTags("The Silmarillion", 1977, ["mythology"])
    ], "J. R. R. Tolkien");

    const lovecraft = await ensureAuthor("H. P.", "Lovecraft");
    await ensureAuthorBooks(lovecraft.id, [
        createBookWithTags("The Call of Cthulhu", null, ["horror", "cosmic horror"]),
        createBookWithoutTags("At the Mountains of Madness", 1936),
        createBookWithTags("The Shadow Over Innsmouth", 1936, ["horror"])
    ], "H. P. Lovecraft");

    const johnGreen = await ensureAuthor("John", "Green");
    await ensureAuthorBooks(johnGreen.id, [
        createBookWithTags("The Fault in Our Stars", null, ["young adult", "drama"]),
        createBookWithoutTags("Looking for Alaska", 2005),
        createBookWithoutTags("Paper Towns", 2008)
    ], "John Green");

    const orwell = await ensureAuthor("George", "Orwell");
    await ensureAuthorBooks(orwell.id, [
        createBookWithTags("1984", 1949, ["dystopia", "classic"]),
        createBookWithoutTags("Animal Farm", 1945)
    ], "George Orwell");

    const christie = await ensureAuthor("Agatha", "Christie");
    await ensureAuthorBooks(christie.id, [
        createBookWithTags("Murder on the Orient Express", 1934, ["mystery", "classic"]),
        createBookWithoutTags("And Then There Were None", 1939),
        createBookWithTags("The Murder of Roger Ackroyd", 1926, ["mystery"])
    ], "Agatha Christie");

    const harperLee = await ensureAuthor("Harper", "Lee");
    await ensureAuthorBooks(harperLee.id, [
        createBookWithTags("To Kill a Mockingbird", 1960, ["classic", "drama"]),
        createBookWithoutTags("Go Set a Watchman", 2015)
    ], "Harper Lee");

    const grrm = await ensureAuthor("George R. R.", "Martin");
    await ensureAuthorBooks(grrm.id, [
        createBookWithTags("A Game of Thrones", 1996, ["fantasy", "epic"]),
        createBookWithoutTags("A Clash of Kings", 1998),
        createBookWithTags("A Storm of Swords", 2000, ["fantasy"])
    ], "George R. R. Martin");

    const rowling = await ensureAuthor("J. K.", "Rowling");
    await ensureAuthorBooks(rowling.id, [
        createBookWithTags("Harry Potter and the Sorcerer's Stone", 1997, ["fantasy", "young adult"]),
        createBookWithoutTags("Harry Potter and the Chamber of Secrets", 1998),
        createBookWithTags("Harry Potter and the Prisoner of Azkaban", 1999, ["fantasy"])
    ], "J. K. Rowling");

    const adams = await ensureAuthor("Douglas", "Adams");
    await ensureAuthorBooks(adams.id, [
        createBookWithTags("The Hitchhiker's Guide to the Galaxy", 1979, ["sci-fi", "humor"]),
        createBookWithoutTags("The Restaurant at the End of the Universe", 1980),
        createBookWithTags("Life, the Universe and Everything", 1982, ["sci-fi"])
    ], "Douglas Adams");

    const king = await ensureAuthor("Stephen", "King");
    await ensureAuthorBooks(king.id, [
        createBookWithTags("The Shining", 1977, ["horror", "thriller"]),
        createBookWithoutTags("It", 1986),
        createBookWithTags("The Stand", 1978, ["horror"])
    ], "Stephen King");

    // --- 5. Livre "Spécial" ---
    const existingSpecialBook = await prisma.book.findFirst({ where: { title: "Le Livre Oublié" } });
    if (!existingSpecialBook) {
        const georgeOrwell = await prisma.author.findFirst({
            where: { firstname: "George", lastname: "Orwell" }
        });
        if (georgeOrwell) {
            await prisma.book.create({
                data: {
                    title: "Le Livre Oublié",
                    author: { connect: { id: georgeOrwell.id } }
                }
            });
            console.log("✅ Livre 'Le Livre Oublié' créé.");
        }
    } else {
        console.log("⚠️  Le Livre Oublié existe déjà.");
    }

    // --- 6. Commentaires et Ratings ---

    const getBook = async (title: string) => prisma.book.findFirst({ where: { title } });

    const addReview = async (bookTitle: string, content: string, value: number, userId: number) => {
        const book = await getBook(bookTitle);
        if (!book) return;

        const existingComment = await prisma.comment.findFirst({
            where: { bookId: book.id, userId }
        });
        if (existingComment) return;

        await prisma.comment.create({
            data: {
                content,
                user: { connect: { id: userId } },
                book: { connect: { id: book.id } }
            }
        });

        // Rating distinct — vérifie l'unicité [bookId, userId]
        await prisma.rating.upsert({
            where: { bookId_userId: { bookId: book.id, userId } },
            update: { value },
            create: {
                value,
                user: { connect: { id: userId } },
                book: { connect: { id: book.id } }
            }
        });
    };

    const addRatingOnly = async (bookTitle: string, value: number, userId: number) => {
        const book = await getBook(bookTitle);
        if (!book) return;

        await prisma.rating.upsert({
            where: { bookId_userId: { bookId: book.id, userId } },
            update: { value },
            create: {
                value,
                user: { connect: { id: userId } },
                book: { connect: { id: book.id } }
            }
        });
    };

    // Interactions
    await addReview("The Lord of the Rings", "Un chef-d'œuvre absolu de l'épique fantasy !", 5, userId1);
    await addReview("The Call of Cthulhu", "L'ambiance est incroyable, très angoissant.", 4, userId2);
    await addReview("The Fault in Our Stars", "Une histoire d'amour bouleversante.", 5, userId2);
    await addReview("1984", "Un livre prophétique et effrayant.", 5, userId1);
    await addReview("Murder on the Orient Express", "Un mystère brillamment résolu.", 4, userId2);
    await addReview("To Kill a Mockingbird", "Un classique intemporel sur la justice.", 5, userId1);
    await addReview("A Game of Thrones", "Un monde complexe et des personnages profonds.", 5, userId2);
    await addReview("Harry Potter and the Sorcerer's Stone", "Le début d'une aventure magique inoubliable.", 5, userId1);
    await addReview("The Hitchhiker's Guide to the Galaxy", "Drôle et absurde, un classique de la SF.", 4, userId2);
    await addReview("The Shining", "Peur pure, une lecture haletante.", 4, userId1);

    await addRatingOnly("The Hobbit", 4, userId1);
    await addRatingOnly("The Silmarillion", 5, userId2);
    await addRatingOnly("At the Mountains of Madness", 4, userId1);
    await addRatingOnly("Looking for Alaska", 4, userId2);
    await addRatingOnly("Paper Towns", 3, userId1);
    await addRatingOnly("Animal Farm", 5, userId2);
    await addRatingOnly("The Shadow Over Innsmouth", 4, userId1);
    await addRatingOnly("And Then There Were None", 5, userId2);
    await addRatingOnly("The Murder of Roger Ackroyd", 4, userId1);
    await addRatingOnly("Go Set a Watchman", 3, userId2);
    await addRatingOnly("A Clash of Kings", 5, userId1);
    await addRatingOnly("A Storm of Swords", 5, userId2);
    await addRatingOnly("Harry Potter and the Chamber of Secrets", 5, userId1);
    await addRatingOnly("Harry Potter and the Prisoner of Azkaban", 5, userId2);
    await addRatingOnly("The Restaurant at the End of the Universe", 4, userId1);
    await addRatingOnly("Life, the Universe and Everything", 4, userId2);
    await addRatingOnly("It", 5, userId1);
    await addRatingOnly("The Stand", 5, userId2);
    await addRatingOnly("Go Set a Watchman", 5, userId1);    
    await addRatingOnly("The Hobbit", 5, userId2);
    await addRatingOnly("The Silmarillion", 5, userId1);
    await addRatingOnly("At the Mountains of Madness", 2, userId2);
    await addRatingOnly("Looking for Alaska", 4, userId1);
    await addRatingOnly("Paper Towns", 3, userId2);
    await addRatingOnly("Animal Farm", 5, userId1);
    await addRatingOnly("The Shadow Over Innsmouth", 4, userId2);
    await addRatingOnly("And Then There Were None", 3, userId1);
    await addRatingOnly("The Murder of Roger Ackroyd", 1, userId2);
    await addRatingOnly("Go Set a Watchman", 3, userId1);
    await addRatingOnly("A Clash of Kings", 5, userId2);
    await addRatingOnly("A Storm of Swords", 5, userId1);

    console.log(
        "Seeding terminé avec succès !\n" +
        "30+ livres, 1 auteur sans livre, 1 livre sans données, tags séparés, script idempotent."
    );
}

main()
    .then(async () => { await prisma.$disconnect(); })
    .catch(async (e) => {
        console.error(e);
        await prisma.$disconnect();
        process.exit(1);
    });
