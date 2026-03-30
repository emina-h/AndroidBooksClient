package com.example.androidbooksclient.model;

public class Rating {
    private int _id;
    private int _value;
    private int _userId;
    private User _user;
    private int _bookId;
    private Book _book;

    public Rating(int value, int userId, int bookId) {
        this._value = value;
        this._userId = userId;
        this._bookId = bookId;
    }

    public int get_id() { return this._id; }
    public int get_value() { return this._value; }
    public int get_userId() { return this._userId; }
    public User get_user() { return this._user; }
    public int get_bookId() { return this._bookId; }
    public Book get_book() { return this._book; }

    public void set_value(int value) { this._value = value; }
    public void set_userId(int userId) { this._userId = userId; }
    public void set_user(User user) { this._user = user; }
    public void set_bookId(int bookId) { this._bookId = bookId; }
    public void set_book(Book book) { this._book = book; }
}
