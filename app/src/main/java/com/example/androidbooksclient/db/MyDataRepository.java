package com.example.androidbooksclient.db;

import androidx.lifecycle.MutableLiveData;

import com.example.androidbooksclient.model.Author;
import com.example.androidbooksclient.model.Book;
import com.example.androidbooksclient.model.User;

import java.util.ArrayList;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyDataRepository {

    BooksAPIService service;

    public void getAllUsers(MutableLiveData<List<User>> foundUsers) {
        service.getData().enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                List<User> userList = new ArrayList<>();
                // On ajoute tous les utilisateurs de la response dans userList puis...
                foundUsers.setValue(userList);
            }
            @Override
            public void onFailure(Call<ResponseBody> call, Throwable throwable) {  }
        });
    }

    public void getAllAuthors(MutableLiveData<List<Author>> foundAuthors) {
        service.getData().enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                List<Author> authorList = new ArrayList<>();
                // On ajoute tous les auteurs de la response dans authorList puis...
                foundAuthors.setValue(authorList);
            }
            @Override
            public void onFailure(Call<ResponseBody> call, Throwable throwable) {  }
        });
    }

    public void getAllBooks(MutableLiveData<List<Book>> foundBooks) {
        service.getData().enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                List<Book> bookList = new ArrayList<>();
                // On ajoute tous les livres de la response dans bookList puis...
                foundBooks.setValue(bookList);
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable throwable) {
            }
        });
    }


}
