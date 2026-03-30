package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.model.Comment;

import java.util.ArrayList;
import java.util.List;

public class CommentsViewModel extends ViewModel {
    private MutableLiveData<List<Comment>> _comments;
    private final MutableLiveData<Comment> _selectedComment = new MutableLiveData<Comment>();

    public MutableLiveData<List<Comment>> getComments() {
        if (_comments == null) {
            _comments = new MutableLiveData<List<Comment>>();
            loadComments();
        }
        return _comments;
    }

    public LiveData<Comment> getSelected() {
        return _selectedComment;
    }
    public void select(Comment comment) {
        _selectedComment.setValue(comment);
    }

    private void loadComments() {
        List<Comment> comments = new ArrayList<>();
        comments.add(new Comment("Comment 1", 1, 1));
        comments.add(new Comment("Comment 2", 2, 2));
        _comments.setValue(comments);
    }
}
