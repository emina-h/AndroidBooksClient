package com.example.androidbooksclient.model;

public class Book {
    private int _id;
    private String _title;
    private Integer _publication_year;
    private int _authorId;
    private Author _author;
    private Tag[] _tags;
    private Comment[] _comments;
    private Rating[] _ratings;

    public Book(String title, Integer publicationYear, int authorId) {
        this._title = title;
        this._publication_year = publicationYear;
        this._authorId = authorId;
    }

    public int get_id() { return this._id; }
    public String get_title() { return this._title; }
    public Integer get_publication_year() { return this._publication_year; }
    public int get_authorId() { return this._authorId; }
    public Author get_author() { return this._author; }
    public Tag[] get_tags() { return this._tags; }
    public Comment[] get_comments() { return this._comments; }
    public Rating[] get_ratings() { return this._ratings; }

    public void set_id(int id) { this._id = id; }
    public void set_title(String title) { this._title = title; }
    public void set_publication_year(Integer publicationYear) { this._publication_year = publicationYear; }
    public void set_authorId(int authorId) { this._authorId = authorId; }
    public void set_author(Author author) { this._author = author; }
    public void set_tags(Tag[] tags) { this._tags = tags; }
    public void set_comments(Comment[] comments) { this._comments = comments; }
    public void set_ratings(Rating[] ratings) { this._ratings = ratings; }
}
