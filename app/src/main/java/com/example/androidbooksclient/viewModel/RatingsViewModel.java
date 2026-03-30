package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.db.MyDataRepository;
import com.example.androidbooksclient.model.Rating;

import java.util.ArrayList;
import java.util.List;

public class RatingsViewModel extends ViewModel {
    private final MyDataRepository _repository = new MyDataRepository();
    private MutableLiveData<List<Rating>> _ratings;
    private final MutableLiveData<Rating> _selectedRating = new MutableLiveData<Rating>();

    public MutableLiveData<List<Rating>> getRatings() {
        if (_ratings == null) {
            _ratings = new MutableLiveData<List<Rating>>();
        }
        //_repository.getAllRatings(_ratings);
        return _ratings;
    }

    public LiveData<Rating> getSelected() {
        return _selectedRating;
    }
    public void select(Rating rating) {
        _selectedRating.setValue(rating);
    }
}
