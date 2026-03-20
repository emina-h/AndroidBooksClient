package com.example.androidbooksclient.view;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidbooksclient.R;

public class BookViewHolder extends RecyclerView.ViewHolder{
    private final TextView _bookTextView;

    public BookViewHolder(@NonNull View itemView) {
        super(itemView);
        _bookTextView = itemView.findViewById(R.id.book_name);
    }

    public TextView getBookTextView() {
        return _bookTextView;
    }
}
