package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.db.MyDataRepository;
import com.example.androidbooksclient.model.Book;

import java.util.ArrayList;
import java.util.List;

public class BooksViewModel extends ViewModel {
    private final MyDataRepository _repository = new MyDataRepository();
    private MutableLiveData<List<Book>> _books;
    private final MutableLiveData<Book> _selectedBook = new MutableLiveData<Book>();

    public MutableLiveData<List<Book>> getBooks() {
        if (_books == null) {
            _books = new MutableLiveData<List<Book>>();
        }
        _repository.getAllBooks(_books);
        return _books;
    }

    public LiveData<Book> getSelected() {
        return _selectedBook;
    }
    public void select(Book book) {
        _selectedBook.setValue(book);
    }
}
