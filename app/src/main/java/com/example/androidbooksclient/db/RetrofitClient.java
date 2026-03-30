package com.example.androidbooksclient.db;

import retrofit2.Retrofit;

public class RetrofitClient {
    private static final String BASE_URL = "http://172.22.115.75:3000/"; // Use 172.22.115.75 for WSL
    private static Retrofit retrofit = null;

    public static BooksAPIService getService() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .build();
        }
        return retrofit.create(BooksAPIService.class);
    }

}
