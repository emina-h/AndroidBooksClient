package com.example.androidbooksclient;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class AuthorViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    private final TextView authorNameTextView;
    AuthorsAdapter.OnAuthorListener onAuthorListener;

    public AuthorViewHolder(@NonNull View itemView, AuthorsAdapter.OnAuthorListener onAuthorListener) {
        super(itemView);
        authorNameTextView = itemView.findViewById(R.id.author_name);
        itemView.setOnClickListener(this);
        this.onAuthorListener = onAuthorListener;
    }

    public TextView getAuthorNameTextView() {
        return authorNameTextView;
    }

    @Override
    public void onClick(View v) {
        this.onAuthorListener.onAuthorClick(getBindingAdapterPosition());
    }
}