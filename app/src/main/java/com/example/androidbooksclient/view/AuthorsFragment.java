package com.example.androidbooksclient.view;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;

import com.example.androidbooksclient.R;

public class AuthorsFragment extends Fragment implements AuthorsAdapter.OnAuthorListener {

    public AuthorsFragment() {
        super(R.layout.fragment_authors);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView authorsView = view.findViewById(R.id.recyclerView);
        authorsView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        authorsView.setAdapter(new AuthorsAdapter(this));
    }

    @Override
    public void onAuthorClick(int position) {
        Navigation.findNavController(requireView()).navigate(R.id.authorDetailsFragment);
    }
}