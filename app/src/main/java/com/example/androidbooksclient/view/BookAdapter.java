package com.example.androidbooksclient.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidbooksclient.R;

public class BookAdapter extends RecyclerView.Adapter<BookViewHolder>{
    private final String[] _books = {
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gay",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
    };


    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.book_view_holder, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        holder.getBookTextView().setText(_books[position]);
    }

    @Override
    public int getItemCount() {
        return _books.length;
    }
}
