package com.example.androidbooksclient.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.androidbooksclient.R;
import com.example.androidbooksclient.viewModel.AuthorsViewModel;

public class AuthorDetailsFragment extends Fragment {

    public AuthorDetailsFragment() {
        super(R.layout.fragment_author_details);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        
        TextView nameView = view.findViewById(R.id.authorName);
        TextView booksView = view.findViewById(R.id.authorBooks);
        
        AuthorsViewModel model =
                new ViewModelProvider(requireActivity()).get(AuthorsViewModel.class);
        
        model.getSelected().observe(getViewLifecycleOwner(), author -> {
            if (author != null) {
                nameView.setText(author.get_firstname() + " " + author.get_lastname());
            }
        });

        model.getSelectedAuthorBooks().observe(getViewLifecycleOwner(), books -> {
            if (booksView != null) {
                if (books != null && books.length > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < books.length; i++) {
                        sb.append(books[i].get_title());
                        if (i < books.length - 1) sb.append("\n");
                    }
                    booksView.setText(sb.toString());
                } else {
                    booksView.setText("No books yet");
                }
            }
        });
    }
}
