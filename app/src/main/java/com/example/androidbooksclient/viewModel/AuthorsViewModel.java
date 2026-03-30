package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.model.Author;

import java.util.ArrayList;
import java.util.List;

public class AuthorsViewModel extends ViewModel {
    private MutableLiveData<List<Author>> _authors;
    private final MutableLiveData<Author> _selectedAuthor = new MutableLiveData<Author>();

    public LiveData<List<Author>> getAuthors() {
        if (_authors == null) {
            _authors = new MutableLiveData<>();
            loadAuthors();
        }
        return _authors;
    }

    public LiveData<Author> getSelected() {
        return _selectedAuthor;
    }

    public void select(Author author) {
        _selectedAuthor.setValue(author);
    }

    private void loadAuthors() {
        // Mock data for now to test selection
        List<Author> authors = new ArrayList<>();
        authors.add(new Author("Gabriel", "García Márquez"));
        authors.add(new Author("Jane", "Austen"));
        authors.add(new Author("Haruki", "Murakami"));
        _authors.setValue(authors);
    }
}
