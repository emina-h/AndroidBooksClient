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

## 1. Introduction

Dans le cadre du projet ABC, nous avons développé une application Android permettant d’interagir avec une API de gestion de livres et d’auteurs, développée en W41. L’objectif principal était de concevoir un client mobile respectant une architecture moderne (MVVM), capable d’afficher et manipuler des données issues d’un backend Prisma.

Nous avons choisi de privilégier une implémentation propre, structurée et maintenable, même s'il n'y a que les fonctionnalités de lecture de la BDD qui ont été implémentées.

---

## 2. Architecture de l’application

### 2.1 MVVM

Nous avons utilisé l’architecture **MVVM (Model - View - ViewModel)**.

* **Model** : représente les données (classes `Book`, `Author`) ainsi que les accès réseau via Retrofit.
* **View** : correspond aux `Activity` et `Fragments` qui affichent les données (UI).
* **ViewModel** : fait le lien entre les données et l’interface, en exposant des données observables (`LiveData`).

### 2.2 Organisation du projet

L’application est structurée en plusieurs couches :

* **UI (racine)**

  * `MainActivity` contenant une `BottomNavigationView`

* **View** :
    * les Fragments :
        * `BooksFragment`
        * `AuthorsFragment`
        * `BookDetailFragment`
        * `AuthorDetailFragment`
    * les ViewHolder :
        * `AuthorViewHolder`
        * `BookViewHolder`
    * les ViewAdapter :
        * `AuthorAdapter`
        * `BookAdapter`

* **ViewModel**

  * `BookViewModel`
  * `AuthorViewModel`
  * `CommentsViewModel`
  * `RatingsViewModel`
  * `TagsViewModel`
  
  pour future implémentation :
  * `UsersViewModel`

* **Model**
    * `Author`
    * `Book`
    * `Comment`
    * `Rating`
    * `Tag`
    
    pour future implémentation :
    * `User`

* **Repository**

  * un unique `MyDataRepository`
  * Centralisation des appels API via Retrofit

* **Réseau**

  * Interface Retrofit (`BooksApiService`)
  * Configuration du client HTTP

### 2.3 Flux de données

1. Le Fragment observe un `LiveData` dans le ViewModel.
2. Le ViewModel appelle le Repository.
3. Le Repository effectue une requête réseau via Retrofit.
4. Les données sont renvoyées et propagées jusqu’à la vue.

---

## 3. Fonctionnalités implémentées

### 3.1 Fonctionnalités fonctionnelles

#### Liste des livres

* Affichage via `RecyclerView`
* Chargement depuis l’API
* Gestion des clics

#### Détail d’un livre

* Affichage du titre, description et tags
* Navigation via fragment

#### Liste des auteurs

* Affichage via `RecyclerView`

#### Détail d’un auteur

* Affichage des livres associés
* Navigation vers le détail d’un livre

---

## 4. Fonctionnalités non implémentées

Certaines fonctionnalités n’ont pas été réalisées par manque de temps ou de complexité :

* Création d’un livre (formulaire + POST API)
* Suppression d’un livre
* Création d’un auteur
* Suppression d’un auteur
* Floating Action Buttons (FAB)
* Gestion des images locales (bonus)
* Vue des users

---

## 5. Ce qui fonctionne correctement

* Navigation entre les fragments
* Chargement des données depuis l’API
* Affichage dynamique avec `RecyclerView`
* Architecture MVVM respectée
* Séparation claire des responsabilités
* Code globalement maintenable et lisible

---

## 6. Difficultés rencontrées

### 6.1 Compréhension de MVVM

La mise en place correcte de MVVM a été complexe :

* Comprendre le rôle exact des ViewModels
* Éviter de mettre de la logique dans les Fragments
* Gérer les `LiveData`

### 6.2 Gestion des appels API

* Configuration de Retrofit
* Gestion des erreurs réseau (techniquement toujours mal configuré, la gestion des erreurs est imprécise)
* Synchronisation des données avec l’interface

### 6.3 Navigation entre fragments

* Passage de données entre fragments

### 6.4 RecyclerView

* Mise en place des adapters
* Gestion des clics sur les items
* Rafraîchissement des données

### 6.5 Temps limité

Le projet étant conséquent, nous avons dû :

* Prioriser les fonctionnalités essentielles
* Abandonner certaines parties (CRUD complet)

---

## 7. Améliorations possibles

Si plus de temps était disponible, nous aurions ajouté :

* Implémentation complète du CRUD
* Ajout des FAB pour création
* Gestion des erreurs utilisateur
* Ajout d’un système de cache local
* Meilleure esthétique

---

## 8. Conclusion

Ce projet nous a permis de :

* Mettre en pratique une architecture moderne Android
* Comprendre les interactions client-serveur
* Structurer une application de manière professionnelle

Même si toutes les fonctionnalités n’ont pas été implémentées, l’objectif principal — produire une application propre et bien architecturée — a été atteint.