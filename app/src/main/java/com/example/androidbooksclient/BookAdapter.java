package com.example.androidbooksclient;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class BookAdapter extends RecyclerView.Adapter<BookViewHolder>{

    private OnBookListener onBookListener;
    private final String[] books = {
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
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
            "Le portrait de dorian gray",
    };

    public BookAdapter(OnBookListener onBookListener ) {
        this.onBookListener= onBookListener;
    }


    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.book_view_holder, parent, false);
        return new BookViewHolder(view,onBookListener);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        holder.getBookTextView().setText(books[position]);
    }

    @Override
    public int getItemCount() {
        return books.length;
    }
    public interface OnBookListener{
        void onBookClick(int position);
    }

}
