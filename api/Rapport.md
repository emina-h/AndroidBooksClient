# Rapport de Sae p42: Android Books Client

## Installation de l'API
```sh
git clone git@git.unistra.fr:halimovic-marchand/p42-abc.git
curl -fsSL https://bun.com/install | bash
cd p42-abc/api/books
bun install
cp .env.example .env && echo "JWT_SECRET=\"$(openssl rand -base64 32)\"" >> .env
bunx prisma migrate deploy
bunx prisma db seed
bun start
```
l'API tourne maintenant sur votre machine. Vous pouvez y accéder à l'addresse http://localhost:3000 .

## Architecture de l'application

## Fonctionnalités implémentés

## Fonctionnalités non-implémentés

## Difficultés rencontrés