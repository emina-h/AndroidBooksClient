package com.example.androidbooksclient.db;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.example.androidbooksclient.model.*;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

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
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONArray array = new JSONArray(response.body().string());
                        List<Author> list = new ArrayList<>();
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            Author a = new Author(obj.getString("firstname"), obj.getString("lastname"));
                            a.set_id(obj.getInt("id"));
                            list.add(a);
                        }
                        foundAuthors.setValue(list);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
            }
        });
    }

    public void getAuthorBooks(int authorId, MutableLiveData<Book[]> booksData) {
        service.getAuthorBooks(authorId).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONArray array = new JSONArray(response.body().string());
                        Book[] books = new Book[array.length()];
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            Integer year = obj.isNull("publication_year") ? null : obj.optInt("publication_year");
                            books[i] = new Book(obj.getString("title"), year, obj.getInt("authorId"));
                        }
                        booksData.setValue(books);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
            }
        });
    }


    public void getAuthor(int authorId, MutableLiveData<Author> authorData) {
        service.getAuthor(authorId).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONObject obj = new JSONObject(response.body().string());
                        Author a = new Author(obj.getString("firstname"), obj.getString("lastname"));
                        authorData.setValue(a);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
            }
        });
    }

    public void getAllBooks(MutableLiveData<List<Book>> foundBooks) {
        service.getBooks().enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONArray array = new JSONArray(response.body().string());
                        List<Book> list = new ArrayList<>();
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            Integer year = obj.isNull("publication_year") ? null : obj.optInt("publication_year");
                            Book b = new Book(obj.getString("title"), year, obj.getInt("authorId"));
                            b.set_id(obj.getInt("id"));
                            list.add(b);
                        }
                        foundBooks.setValue(list);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
            }
        });
    }

    public void getBookDetails(int bookId, MutableLiveData<Book> bookDetail) {
        service.getBook(bookId).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONObject obj = new JSONObject(response.body().string());
                        Integer year = obj.isNull("publication_year") ? null : obj.optInt("publication_year");
                        Book b = new Book(obj.getString("title"), year, obj.getInt("authorId"));
                        b.set_id(obj.getInt("id"));
                        bookDetail.setValue(b);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
            }
        });
    }

    public void getBookTags(int bookId, MutableLiveData<Tag[]> tagsData) {
        service.getBookTags(bookId).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONArray array = new JSONArray(response.body().string());
                        Tag[] tags = new Tag[array.length()];
                        for (int i = 0; i < array.length(); i++) {
                            tags[i] = new Tag(array.getJSONObject(i).getString("name"));
                        }
                        tagsData.setValue(tags);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
            }
        });
    }

    public void getBookComments(int bookId, MutableLiveData<Comment[]> commentsData) {
        service.getBookComments(bookId).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONArray array = new JSONArray(response.body().string());
                        Comment[] comments = new Comment[array.length()];
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            comments[i] = new Comment(obj.getString("content"), obj.getInt("userId"), obj.getInt("bookId"));
                        }
                        commentsData.setValue(comments);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
            }
        });
    }

    public void getBookRatings(int bookId, MutableLiveData<Rating[]> ratingsData) {
        service.getBookRatings(bookId).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        JSONArray array = new JSONArray(response.body().string());
                        Rating[] ratings = new Rating[array.length()];
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            ratings[i] = new Rating(obj.getInt("value"), obj.getInt("userId"), obj.getInt("bookId"));
                        }
                        ratingsData.setValue(ratings);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
            }
        });
    }

    public void getBookAverageRating(int bookId, MutableLiveData<Double> averageRatingData) {
        service.getBookAverageRating(bookId).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<ResponseBody> call, @NonNull Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful() && response.body() != null) {
                        String body = response.body().string();
                        // Support both {"average": X} and just the number X
                        try {
                            JSONObject obj = new JSONObject(body);
                            averageRatingData.setValue(obj.getDouble("average"));
                        } catch (JSONException e) {
                            averageRatingData.setValue(Double.parseDouble(body));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ResponseBody> call, @NonNull Throwable t) {
            }
        });
    }
}
