package com.example.androidbooksclient.view;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import com.example.androidbooksclient.R;

import java.io.Console;

public class BookFragment extends Fragment implements BookAdapter.OnBookListener {

    public static final String REQUEST_KEY = "BookRKey";
    public static final String MESSAGE_KEY = "BookMKey";
    public BookFragment() {
        super(R.layout.fragment_book);
    }

    @Override
    public void onViewCreated(@NonNull View view,Bundle savedInstanceState) {
        super.onViewCreated(view,savedInstanceState);
        RecyclerView recyclerView = view.findViewById(R.id.bookRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        recyclerView.setAdapter(new BookAdapter(this));

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onBookClick(int position){
        Bundle bundle=new Bundle();
        bundle.putString(MESSAGE_KEY,Integer.toString(position));
        getParentFragmentManager().setFragmentResult(REQUEST_KEY,bundle);
        Navigation.findNavController(requireView()).navigate(R.id.bookDetailsFragment);
    }
}