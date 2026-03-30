package com.example.androidbooksclient.db;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;

public interface BooksAPIService {
    @GET("authors")
    Call<ResponseBody> getAuthors();

    @GET("books")
    Call<ResponseBody> getBooks();

    @GET("tags")
    Call<ResponseBody> getTags();


}
