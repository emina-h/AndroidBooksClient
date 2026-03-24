package com.example.androidbooksclient.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.androidbooksclient.R;

public class AuthorDetailsFragment extends Fragment {

    String authorId;
    public AuthorDetailsFragment() {
        super(R.layout.fragment_author_details);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState){
        super.onViewCreated(view, savedInstanceState);
        /*view.findViewById(R.id.buttonSadBack).setOnClickListener(v -> {
            getParentFragmentManager().popBackStack();
        });*/

        getParentFragmentManager().setFragmentResultListener(AuthorsFragment.REQUEST_KEY,this,(requestKey, result) -> {
            authorId= result.getString(AuthorsFragment.MESSAGE_KEY);
            TextView textView = view.findViewById(R.id.authorDesc);
            textView.setText(authorId);
        });
    }

}