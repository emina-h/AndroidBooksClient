package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.model.Book;

import java.util.ArrayList;
import java.util.List;

public class BooksViewModel extends ViewModel {
    private MutableLiveData<List<Book>> _books;
    private final MutableLiveData<Book> _selectedBook = new MutableLiveData<Book>();

    public MutableLiveData<List<Book>> getBooks() {
        if (_books == null) {
            _books = new MutableLiveData<List<Book>>();
            loadBooks();
        }
        return _books;
    }

    public LiveData<Book> getSelected() {
        return _selectedBook;
    }
    public void select(Book book) {
        _selectedBook.setValue(book);
    }

    private void loadBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Cent ans de solitude", 1967, 1));
        books.add(new Book("Orgueil et Préjugés", 1813, 2));
        books.add(new Book("Kafka sur le rivage", 2002, 3));
        books.add(new Book("L'Étranger", 1942, 4));
        books.add(new Book("Mrs Dalloway", 1925, 5));
        _books.setValue(books);
    }
}
