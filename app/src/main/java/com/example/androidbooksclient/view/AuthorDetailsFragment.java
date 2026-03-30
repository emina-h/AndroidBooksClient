package com.example.androidbooksclient.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidbooksclient.R;
import com.example.androidbooksclient.model.Book;
import com.example.androidbooksclient.viewModel.AuthorsViewModel;
import com.example.androidbooksclient.viewModel.BooksViewModel;

import java.util.Arrays;

public class AuthorDetailsFragment extends Fragment implements BookAdapter.OnBookListener {

    private BookAdapter _adapter;
    private AuthorsViewModel _authorsViewModel;
    private BooksViewModel _booksViewModel;

    public AuthorDetailsFragment() {
        super(R.layout.fragment_author_details);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        
        TextView nameView = view.findViewById(R.id.authorName);
        TextView noBooksView = view.findViewById(R.id.noBooksText);
        RecyclerView recyclerView = view.findViewById(R.id.authorBooksRecycler);
        
        _authorsViewModel = new ViewModelProvider(requireActivity()).get(AuthorsViewModel.class);
        _booksViewModel = new ViewModelProvider(requireActivity()).get(BooksViewModel.class);

        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        _adapter = new BookAdapter(this);
        recyclerView.setAdapter(_adapter);
        
        _authorsViewModel.getSelected().observe(getViewLifecycleOwner(), author -> {
            if (author != null) {
                nameView.setText(author.get_firstname() + " " + author.get_lastname());
            }
        });

        _authorsViewModel.getSelectedAuthorBooks().observe(getViewLifecycleOwner(), books -> {
            if (books != null && books.length > 0) {
                noBooksView.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
                _adapter.setBooks(Arrays.asList(books));
            } else {
                noBooksView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
                _adapter.setBooks(Arrays.asList(new Book[0]));
            }
        });
    }

    @Override
    public void onBookClick(int position) {
        Book[] books = _authorsViewModel.getSelectedAuthorBooks().getValue();
        if (books != null && position < books.length) {
            _booksViewModel.select(books[position]);
            Navigation.findNavController(requireView()).navigate(R.id.bookDetailsFragment);
        }
    }
}
