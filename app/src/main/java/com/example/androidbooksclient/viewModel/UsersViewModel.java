package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.db.MyDataRepository;
import com.example.androidbooksclient.model.User;

import java.util.ArrayList;
import java.util.List;

public class UsersViewModel extends ViewModel {
    private final MyDataRepository _repository = new MyDataRepository();
    private MutableLiveData<List<User>> _users;
    private final MutableLiveData<User> _selectedUser = new MutableLiveData<User>();

    public LiveData<List<User>> getUsers() {
        if (_users == null) {
            _users = new MutableLiveData<List<User>>();
        }
        //_repository.getAllUsers(_users);
        return _users;
    }

    public LiveData<User> getSelected() {
        return _selectedUser;
    }
    public void select(User user) {
        _selectedUser.setValue(user);
    }

}
