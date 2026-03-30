package com.example.androidbooksclient.db;

import retrofit2.Retrofit;

public class RetrofitClient {
    Retrofit retrofit = new Retrofit.Builder()
            .baseUrl("http://localhost:3000")
            .build();
    BooksAPIService service = retrofit.create(BooksAPIService.class);
}
