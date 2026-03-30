package com.example.androidbooksclient.model;

import java.util.Date;

public class Comment {
    private int _id;
    private String _content;
    private Date _createdAt;
    private Date _updatedAt;
    private int _userId;
    private User _user;
    private int _bookId;
    private Book _book;

    public Comment(String content, int userId, int bookId) {
        this._content = content;
        this._userId = userId;
        this._bookId = bookId;
    }

    public int get_id() { return this._id; }
    public String get_content() { return this._content; }
    public Date get_createdAt() { return this._createdAt; }
    public Date get_updatedAt() { return this._updatedAt; }
    public int get_userId() { return this._userId; }
    public User get_user() { return this._user; }
    public int get_bookId() { return this._bookId; }
    public Book get_book() { return this._book; }

    public void set_content(String content) { this._content = content; }
    public void set_createdAt(Date createdAt) { this._createdAt = createdAt; }
    public void set_updatedAt(Date updatedAt) { this._updatedAt = updatedAt; }
    public void set_userId(int userId) { this._userId = userId; }
    public void set_user(User user) { this._user = user; }
    public void set_bookId(int bookId) { this._bookId = bookId; }
    public void set_book(Book book) { this._book = book; }
}
