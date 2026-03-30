package com.example.androidbooksclient.db;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;

public interface BooksAPIService {
    @GET("http://localhost:3000")
    Call<ResponseBody> getData();
}
