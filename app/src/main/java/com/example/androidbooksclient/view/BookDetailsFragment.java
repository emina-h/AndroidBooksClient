package com.example.androidbooksclient.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.androidbooksclient.R;
import com.example.androidbooksclient.viewModel.BooksViewModel;


public class BookDetailsFragment extends Fragment {

    public BookDetailsFragment() {
        super(R.layout.fragment_book_details);
    }

    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView titleView = view.findViewById(R.id.bookTitle);
        TextView yearView = view.findViewById(R.id.bookYear);
        TextView authorView = view.findViewById(R.id.bookAuthor);
        TextView tagsView = view.findViewById(R.id.bookTags);
        TextView averageRatingView = view.findViewById(R.id.bookAverageRating);
        TextView ratingsView = view.findViewById(R.id.bookRatings);
        TextView commentsView = view.findViewById(R.id.bookComments);

        BooksViewModel model = new ViewModelProvider(requireActivity()).get(BooksViewModel.class);

        model.getSelected().observe(getViewLifecycleOwner(), book -> {
            if (book != null) {
                if (titleView != null) titleView.setText(book.get_title());
                if (yearView != null) {
                    yearView.setText("Published: " + (book.get_publication_year() != null ? book.get_publication_year() : "N/A"));
                }
                if (authorView != null) {
                    if (book.get_author() != null) {
                        authorView.setText("Author: " + book.get_author().get_firstname() + " " + book.get_author().get_lastname());
                    } else {
                        authorView.setText("Author: Unknown");
                    }
                }
            }
        });

        model.getSelectedBookAuthor().observe(getViewLifecycleOwner(), author -> {
            if (authorView != null) {
                if (author != null) {
                    authorView.setText("Author: " + author.get_firstname() + " " + author.get_lastname());
                } else {
                    authorView.setText("Author: Unknown");
                }
            }
        });

        model.getSelectedBookTags().observe(getViewLifecycleOwner(), tags -> {
            if (tagsView != null) {
                if (tags != null && tags.length > 0) {
                    StringBuilder sb = new StringBuilder("Tags: ");
                    for (int i = 0; i < tags.length; i++) {
                        sb.append(tags[i].get_name());
                        if (i < tags.length - 1) sb.append(", ");
                    }
                    tagsView.setText(sb.toString());
                } else {
                    tagsView.setText("Tags: None");
                }
            }
        });

        model.getSelectedBookAverageRating().observe(getViewLifecycleOwner(), avg -> {
            if (averageRatingView != null) {
                if (avg != null) {
                    averageRatingView.setText("Average Rating: " + String.format("%.1f", avg) + "/5");
                } else {
                    averageRatingView.setText("Average Rating: N/A");
                }
            }
        });

        model.getSelectedBookRatings().observe(getViewLifecycleOwner(), ratings -> {
            if (ratingsView != null) {
                if (ratings != null && ratings.length > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < ratings.length; i++) {
                        sb.append(ratings[i].get_value()).append("/5");
                        if (i < ratings.length - 1) sb.append(", ");
                    }
                    ratingsView.setText(sb.toString());
                } else {
                    ratingsView.setText("No ratings yet");
                }
            }
        });

        model.getSelectedBookComments().observe(getViewLifecycleOwner(), comments -> {
            if (commentsView != null) {
                if (comments != null && comments.length > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < comments.length; i++) {
                        sb.append("- ").append(comments[i].get_content());
                        if (i < comments.length - 1) sb.append("\n");
                    }
                    commentsView.setText(sb.toString());
                } else {
                    commentsView.setText("No comments yet");
                }
            }
        });
    }
}
