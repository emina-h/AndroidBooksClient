package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.db.MyDataRepository;
import com.example.androidbooksclient.model.Tag;

import java.util.ArrayList;
import java.util.List;

public class TagsViewModel extends ViewModel {
    private final MyDataRepository _repository = new MyDataRepository();
    private MutableLiveData<List<Tag>> _tags;
    private final MutableLiveData<Tag> _selectedTag = new MutableLiveData<Tag>();

    public MutableLiveData<List<Tag>> getTags() {
        if (_tags == null) {
            _tags = new MutableLiveData<List<Tag>>();
        }
        _repository.getAllTags(_tags);
        return _tags;
    }

    public LiveData<Tag> getSelected() {
        return _selectedTag;
    }
    public void select(Tag tag) {
        _selectedTag.setValue(tag);
    }
}
