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
import com.example.androidbooksclient.model.Book;
import com.example.androidbooksclient.viewModel.BooksViewModel;

import java.util.List;

public class BookFragment extends Fragment implements BookAdapter.OnBookListener {

    public static final String REQUEST_KEY = "BookRKey";
    public static final String MESSAGE_KEY = "BookMKey";
    private BookAdapter _adapter;
    private BooksViewModel _viewModel;

    public BookFragment() {
        super(R.layout.fragment_book);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        _viewModel = new ViewModelProvider(requireActivity()).get(BooksViewModel.class);

        RecyclerView recyclerView = view.findViewById(R.id.bookRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        _adapter = new BookAdapter(this);
        recyclerView.setAdapter(_adapter);

        _viewModel.getBooks().observe(getViewLifecycleOwner(), books -> _adapter.setBooks(books));
    }

    @Override
    public void onBookClick(int position) {
        List<Book> books = _viewModel.getBooks().getValue();
        if (books != null && position < books.size()) {
            _viewModel.select(books.get(position));
            Navigation.findNavController(requireView()).navigate(R.id.bookDetailsFragment);
        }
    }
}
