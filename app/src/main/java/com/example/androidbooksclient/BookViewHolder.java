package com.example.androidbooksclient;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class BookViewHolder extends RecyclerView.ViewHolder{
    private final TextView bookTextView;

    public BookViewHolder(@NonNull View itemView) {
        super(itemView);
        bookTextView = itemView.findViewById(R.id.book_name);
    }

    public TextView getBookTextView() {
        return bookTextView;
    }
}
