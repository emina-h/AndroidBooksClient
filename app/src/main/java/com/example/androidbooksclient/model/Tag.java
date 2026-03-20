package com.example.androidbooksclient.model;

public class Tag {
    private int _id;
    private String _name;
    private Book[] _books;

    public Tag(String name) {
        this._name = name;
    }
    public int get_id() { return this._id; }
    public String get_name() { return this._name; }

    public void set_name(String name) { this._name = name; }
}
