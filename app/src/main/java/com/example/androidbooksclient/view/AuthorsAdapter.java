package com.example.androidbooksclient.view;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidbooksclient.R;
import com.example.androidbooksclient.model.Author;

import java.util.ArrayList;
import java.util.List;


public class AuthorsAdapter extends RecyclerView.Adapter<AuthorViewHolder> {
    private List<Author> _authors = new ArrayList<>();
    private final OnAuthorListener _onAuthorListener;

    public AuthorsAdapter(OnAuthorListener onAuthorListener) {
        this._onAuthorListener = onAuthorListener;
    }

    public void setAuthors(List<Author> authors) {
        this._authors = authors;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AuthorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.author_view_holder, parent, false);
        return new AuthorViewHolder(view, this._onAuthorListener);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull AuthorViewHolder holder, int position) {
        Author author = _authors.get(position);
        holder.getAuthorNameTextView().setText(author.get_firstname() + " " + author.get_lastname());
    }

    @Override
    public int getItemCount() {
        return _authors.size();
    }

    public interface OnAuthorListener {
        void onAuthorClick(int position);
    }
}
