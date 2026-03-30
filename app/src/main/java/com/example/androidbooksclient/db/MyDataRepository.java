package com.example.androidbooksclient.db;

import androidx.lifecycle.MutableLiveData;
import com.example.androidbooksclient.model.*;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyDataRepository {
    private final BooksAPIService service = RetrofitClient.getService();

    public void getAllAuthors(MutableLiveData<List<Author>> foundAuthors) {
        service.getAuthors().enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONArray array = new JSONArray(response.body().string());
                        List<Author> list = new ArrayList<>();
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            Author a = new Author(obj.getString("firstname"), obj.getString("lastname"));
                            // On peut aussi setter l'ID si nécessaire via un setter
                            list.add(a);
                        }
                        foundAuthors.setValue(list);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
            }
        });
    }

    public void getAllBooks(MutableLiveData<List<Book>> foundBooks) {
        service.getBooks().enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONArray array = new JSONArray(response.body().string());
                        List<Book> list = new ArrayList<>();
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            list.add(new Book(obj.getString("title"), obj.optInt("publication_year"), obj.getInt("authorId")));
                        }
                        foundBooks.setValue(list);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
            }
        });
    }

    public void getAllTags(MutableLiveData<List<Tag>> foundTags) {
        service.getTags().enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONArray array = new JSONArray(response.body().string());
                        List<Tag> list = new ArrayList<>();
                        for (int i = 0; i < array.length(); i++) {
                            list.add(new Tag(array.getJSONObject(i).getString("name")));
                        }
                        foundTags.setValue(list);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
            }
        });
    }
}