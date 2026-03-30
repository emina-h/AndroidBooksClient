package com.example.androidbooksclient.view;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;

import com.example.androidbooksclient.R;
import com.example.androidbooksclient.model.Author;
import com.example.androidbooksclient.viewModel.AuthorsViewModel;

import java.util.List;

public class AuthorsFragment extends Fragment implements AuthorsAdapter.OnAuthorListener {

    public static final String REQUEST_KEY = "AuthorRKey";
    public static final String MESSAGE_KEY = "AuthorMKey";
    private AuthorsAdapter _adapter;
    private AuthorsViewModel _viewModel;


    public AuthorsFragment() {
        super(R.layout.fragment_authors);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        _viewModel = new ViewModelProvider(requireActivity()).get(AuthorsViewModel.class);
        
        RecyclerView authorsView = view.findViewById(R.id.recyclerView);
        authorsView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        _adapter = new AuthorsAdapter(this);
        authorsView.setAdapter(_adapter);

        _viewModel.getAuthors().observe(getViewLifecycleOwner(), authors -> _adapter.setAuthors(authors));
    }

    @Override
    public void onAuthorClick(int position) {
        List<Author> authors = _viewModel.getAuthors().getValue();
        if (authors != null && position >= 0 && position < authors.size()) {
            Author selectedAuthor = authors.get(position);
            _viewModel.select(selectedAuthor);
            
            Bundle bundle = new Bundle();
            bundle.putString(MESSAGE_KEY, Integer.toString(position));
            getParentFragmentManager().setFragmentResult(REQUEST_KEY, bundle);
            Navigation.findNavController(requireView()).navigate(R.id.authorDetailsFragment);
        }
    }
}
