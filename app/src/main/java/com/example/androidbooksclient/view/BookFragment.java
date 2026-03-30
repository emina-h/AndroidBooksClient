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
import com.example.androidbooksclient.viewModel.BooksViewModel;

public class BookFragment extends Fragment implements BookAdapter.OnBookListener {

    public static final String REQUEST_KEY = "BookRKey";
    public static final String MESSAGE_KEY = "BookMKey";
    private BookAdapter _adapter;

    public BookFragment() {
        super(R.layout.fragment_book);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        BooksViewModel _viewModel = new ViewModelProvider(requireActivity()).get(BooksViewModel.class);

        RecyclerView recyclerView = view.findViewById(R.id.bookRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        _adapter = new BookAdapter(this);
        recyclerView.setAdapter(_adapter);

        _viewModel.getBooks().observe(getViewLifecycleOwner(), books -> _adapter.setBooks(books));
    }

    @Override
    public void onBookClick(int position) {
        Bundle bundle = new Bundle();
        bundle.putString(MESSAGE_KEY, Integer.toString(position));
        getParentFragmentManager().setFragmentResult(REQUEST_KEY, bundle);
        Navigation.findNavController(requireView()).navigate(R.id.bookDetailsFragment);
    }
}
