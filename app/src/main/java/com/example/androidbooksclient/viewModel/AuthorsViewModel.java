package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.db.MyDataRepository;
import com.example.androidbooksclient.model.Author;
import com.example.androidbooksclient.model.Book;

import java.util.List;

public class AuthorsViewModel extends ViewModel {
    private final MyDataRepository _repository = new MyDataRepository();
    private MutableLiveData<List<Author>> _authors;
    private final MutableLiveData<Author> _selectedAuthor = new MutableLiveData<>();
    private final MutableLiveData<Book[]> _selectedAuthorBooks = new MutableLiveData<>();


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
        // Reset old values
        _selectedAuthorBooks.setValue(null);

        _selectedAuthor.setValue(author);
        if (author != null) {
            _repository.getAuthorBooks(author.get_id(), _selectedAuthorBooks);
        }
    }

    public LiveData<Book[]> getSelectedAuthorBooks() {
        return _selectedAuthorBooks;
    }
}
