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
        
        TextView textView = view.findViewById(R.id.authorDesc);
        
        AuthorsViewModel model =
                new ViewModelProvider(requireActivity()).get(AuthorsViewModel.class);
        
        model.getSelected().observe(getViewLifecycleOwner(), author -> {
            if (author != null) {
                textView.setText(author.get_firstname() + " " + author.get_lastname());
            }
        });
    }
}
