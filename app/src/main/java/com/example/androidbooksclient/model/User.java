package com.example.androidbooksclient.model;

public class User {
    private int _id;
    private String _email;
    private String _password;
    private String _username;
    private Comment[] _comments;
    private Rating[] _ratings;

    public User(String email, String password, String username) {
        this._email = email;
        this._password = password;
        this._username = username;
    }

    public int get_id() { return this._id; }
    public String get_email() { return this._email; }
    public String get_password() { return this._password; }
    public String get_username() { return this._username; }
    public Comment[] get_comments() { return this._comments; }
    public Rating[] get_ratings() { return this._ratings; }

    public void set_email(String email) { this._email = email; }
    public void set_password(String password) { this._password = password; }
    public void set_username(String username) { this._username = username; }
    public void set_comments(Comment[] comments) { this._comments = comments; }
    public void set_ratings(Rating[] ratings) { this._ratings = ratings; }
}
