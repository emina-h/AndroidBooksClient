package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.db.MyDataRepository;
import com.example.androidbooksclient.model.Author;
import com.example.androidbooksclient.model.Book;
import com.example.androidbooksclient.model.Comment;
import com.example.androidbooksclient.model.Rating;
import com.example.androidbooksclient.model.Tag;

import java.util.List;

public class BooksViewModel extends ViewModel {
    private final MyDataRepository _repository = new MyDataRepository();
    private MutableLiveData<List<Book>> _books;
    private final MutableLiveData<Book> _selectedBook = new MutableLiveData<>();
    
    private final MutableLiveData<Tag[]> _selectedBookTags = new MutableLiveData<>();
    private final MutableLiveData<Comment[]> _selectedBookComments = new MutableLiveData<>();
    private final MutableLiveData<Rating[]> _selectedBookRatings = new MutableLiveData<>();
    private final MutableLiveData<Double> _selectedBookAverageRating = new MutableLiveData<>();
    private final MutableLiveData<Author> _selectedBookAuthor = new MutableLiveData<>();

    public MutableLiveData<List<Book>> getBooks() {
        if (_books == null) {
            _books = new MutableLiveData<>();
        }
        _repository.getAllBooks(_books);
        return _books;
    }

    public LiveData<Book> getSelected() {
        return _selectedBook;
    }

    public void select(Book book) {
        // Reset old values
        _selectedBookAuthor.setValue(null);
        _selectedBookTags.setValue(null);
        _selectedBookComments.setValue(null);
        _selectedBookRatings.setValue(null);
        _selectedBookAverageRating.setValue(null);

        _selectedBook.setValue(book);
        if (book != null) {
            _repository.getAuthor(book.get_authorId(), _selectedBookAuthor);
            _repository.getBookTags(book.get_id(), _selectedBookTags);
            _repository.getBookComments(book.get_id(), _selectedBookComments);
            _repository.getBookRatings(book.get_id(), _selectedBookRatings);
            _repository.getBookAverageRating(book.get_id(), _selectedBookAverageRating);
        }
    }

    public LiveData<Tag[]> getSelectedBookTags() { return _selectedBookTags; }
    public LiveData<Comment[]> getSelectedBookComments() { return _selectedBookComments; }
    public LiveData<Rating[]> getSelectedBookRatings() { return _selectedBookRatings; }
    public LiveData<Double> getSelectedBookAverageRating() { return _selectedBookAverageRating; }
    public LiveData<Author> getSelectedBookAuthor() { return _selectedBookAuthor; }
}
