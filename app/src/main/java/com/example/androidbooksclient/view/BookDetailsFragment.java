package com.example.androidbooksclient.view;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.androidbooksclient.R;

public class BookDetailsFragment extends Fragment {

    private String bookId;
    public BookDetailsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_book_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        /*view.findViewById(R.id.buttonSadBack).setOnClickListener(v -> {
            getParentFragmentManager().popBackStack();
        });*/

        getParentFragmentManager().setFragmentResultListener(BookFragment.REQUEST_KEY,this,(requestKey, result) -> {
            bookId= result.getString(BookFragment.MESSAGE_KEY);
            TextView textView = view.findViewById(R.id.bookTitle);
            textView.setText(bookId);
        });
    }
}