package com.example.androidbooksclient.view;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidbooksclient.R;

public class BookViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{

    private BookAdapter.OnBookListener onBookListener;
    private final TextView bookTextView;

    public BookViewHolder(@NonNull View itemView) {
        super(itemView);
        bookTextView = itemView.findViewById(R.id.book_name);
    }
    public BookViewHolder(@NonNull View itemView, BookAdapter.OnBookListener onBookListener) {
        super(itemView);
        bookTextView = itemView.findViewById(R.id.book_name);
        itemView.setOnClickListener(this);
        this.onBookListener=onBookListener;
    }
    public TextView getBookTextView() {
        return bookTextView;
    }
    @Override
    public void onClick(View v){
        this.onBookListener.onBookClick(getBindingAdapterPosition());
    }
}
