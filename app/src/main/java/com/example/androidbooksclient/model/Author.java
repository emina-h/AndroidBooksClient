package com.example.androidbooksclient.model;

public class Author {
    private int _id;
    private String _firstname;
    private String _lastname;
    private Book[] _books;

    public Author(String firstname, String lastname) {
        this._firstname = firstname;
        this._lastname = lastname;
    }

    public int get_id() { return this._id; }
    public String get_firstname() { return this._firstname; }
    public String get_lastname() { return this._lastname; }
    public Book[] get_books() { return this._books; }

    public void set_id(int id) { this._id = id; }
    public void set_firstname(String firstname) { this._firstname = firstname; }
    public void set_lastname(String lastname) { this._lastname = lastname; }
    public void set_books(Book[] books) { this._books = books; }
}
