package com.example.androidbooksclient.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidbooksclient.R;
import com.example.androidbooksclient.model.Book;

import java.util.ArrayList;
import java.util.List;


public class BookAdapter extends RecyclerView.Adapter<BookViewHolder>{

    private final OnBookListener onBookListener;
    private List<Book> _books = new ArrayList<>();

    public BookAdapter(OnBookListener onBookListener ) {
        this.onBookListener= onBookListener;
    }

    public void setBooks(List<Book> books) {
        this._books = books;
        notifyDataSetChanged();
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
        Book book = _books.get(position);
        holder.getBookTextView().setText(book.get_title());
    }

    @Override
    public int getItemCount() {
        return _books.size();
    }
    public interface OnBookListener{
        void onBookClick(int position);
    }

}
