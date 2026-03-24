package com.example.androidbooksclient.view;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidbooksclient.R;

public class AuthorViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    private final TextView _authorNameTextView;
    final AuthorsAdapter.OnAuthorListener _onAuthorListener;

    public AuthorViewHolder(@NonNull View itemView, AuthorsAdapter.OnAuthorListener _onAuthorListener) {
        super(itemView);
        _authorNameTextView = itemView.findViewById(R.id.author_name);
        itemView.setOnClickListener(this);
        this._onAuthorListener = _onAuthorListener;
    }

    public TextView getAuthorNameTextView() {
        return _authorNameTextView;
    }

    @Override
    public void onClick(View v) {
        this._onAuthorListener.onAuthorClick(getBindingAdapterPosition());
    }
}