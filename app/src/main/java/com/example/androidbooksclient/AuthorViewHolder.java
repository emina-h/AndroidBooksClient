package com.example.androidbooksclient;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class AuthorViewHolder extends RecyclerView.ViewHolder {
    private final TextView authorNameTextView;

    public AuthorViewHolder(@NonNull View itemView) {
        super(itemView);
        authorNameTextView = itemView.findViewById(R.id.author_name);
    }

    public TextView getAuthorNameTextView() {
        return authorNameTextView;
    }
}