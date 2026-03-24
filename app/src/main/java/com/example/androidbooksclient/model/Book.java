package com.example.androidbooksclient.model;

public class Book {
    private int _id;
    private String _title;
    private int _publication_year; // peut être null
    private int _authorId;
    private Author _author;
    private Tag[] _tags;

    public Book(String title, int publicationYear, int authorId) {
        this._title = title;
        this._publication_year = publicationYear;
        this._authorId = authorId;
    }

    public int get_id() { return this._id; }
    public String get_title() { return this._title; }
    public int get_publication_year() { return this._publication_year; }

    public void set_title(String title) { this._title = title; }
    public void set_publication_year(int publicationYear) { this._publication_year = publicationYear; }
}
