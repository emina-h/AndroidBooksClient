package com.example.androidbooksclient.view;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androidbooksclient.R;
import com.example.androidbooksclient.viewModel.AuthorsViewModel;
import com.example.androidbooksclient.viewModel.BooksViewModel;

public class BookDetailsFragment extends Fragment {

    private String bookId;
    public BookDetailsFragment() {
        super(R.layout.fragment_book_details);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        /*view.findViewById(R.id.buttonSadBack).setOnClickListener(v -> {
            getParentFragmentManager().popBackStack();
        });*/

        TextView textView = view.findViewById(R.id.bookDesc);

        BooksViewModel model =
                new ViewModelProvider(requireActivity()).get(BooksViewModel.class);

        model.getSelected().observe(getViewLifecycleOwner(), book -> {
            if (book != null) {
                textView.setText(book.get_title());
            }
        });
    }
}