package com.example.androidbooksclient.db;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface BooksAPIService {
    @GET("authors")
    Call<ResponseBody> getAuthors();

    @GET("authors/{id}")
    Call<ResponseBody> getAuthor(@Path("id") int id);

    @GET("authors/{id}/books")
    Call<ResponseBody> getAuthorBooks(@Path("id") int id);

    @GET("books")
    Call<ResponseBody> getBooks();

    @GET("books/{id}")
    Call<ResponseBody> getBook(@Path("id") int id);

    @GET("books/{id}/tags")
    Call<ResponseBody> getBookTags(@Path("id") int id);

    @GET("books/{id}/comments")
    Call<ResponseBody> getBookComments(@Path("id") int id);

    @GET("books/{id}/ratings")
    Call<ResponseBody> getBookRatings(@Path("id") int id);

    @GET("books/{id}/ratings/average")
    Call<ResponseBody> getBookAverageRating(@Path("id") int id);
}
