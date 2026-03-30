package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.db.MyDataRepository;
import com.example.androidbooksclient.model.Author;

import java.util.ArrayList;
import java.util.List;

public class AuthorsViewModel extends ViewModel {
    private final MyDataRepository _repository = new MyDataRepository();
    private MutableLiveData<List<Author>> _authors;
    private final MutableLiveData<Author> _selectedAuthor = new MutableLiveData<Author>();

    public LiveData<List<Author>> getAuthors() {
        if (_authors == null) {
            _authors = new MutableLiveData<>();
        }
        _repository.getAllAuthors(_authors);
        return _authors;
    }

    public LiveData<Author> getSelected() {
        return _selectedAuthor;
    }

    public void select(Author author) {
        _selectedAuthor.setValue(author);
    }
}
