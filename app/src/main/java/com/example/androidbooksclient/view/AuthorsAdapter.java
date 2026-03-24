package com.example.androidbooksclient.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidbooksclient.R;


public class AuthorsAdapter extends RecyclerView.Adapter<AuthorViewHolder> {
    private final String[] _authors = {
            "Gabriel García Márquez",
            "Jane Austen",
            "Haruki Murakami",
            "Albert Camus",
            "Virginia Woolf",
            "Franz Kafka",
            "Chimamanda Ngozi Adichie",
            "Ernest Hemingway",
            "Simone de Beauvoir",
            "Italo Calvino",
            "Toni Morrison",
            "Jorge Luis Borges",
            "Marcel Proust",
            "Agatha Christie",
            "Fiodor Dostoïevski",
            "George Orwell",
            "Toni Morrison",
            "Umberto Eco",
            "J.K. Rowling",
            "Charles Dickens",
            "Mary Shelley",
            "Leo Tolstoï",
            "Gustave Flaubert",
            "Emily Brontë"
    };
    private final OnAuthorListener _onAuthorListener;

    public AuthorsAdapter(OnAuthorListener onAuthorListener) {
        this._onAuthorListener = onAuthorListener;
    }


    @NonNull
    @Override
    public AuthorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.author_view_holder, parent, false);
        return new AuthorViewHolder(view, this._onAuthorListener);
    }

    @Override
    public void onBindViewHolder(@NonNull AuthorViewHolder holder, int position) {
        holder.getAuthorNameTextView().setText(_authors[position]);
    }

    @Override
    public int getItemCount() {
        return _authors.length;
    }

    public interface OnAuthorListener {
        void onAuthorClick(int position);
    }
}