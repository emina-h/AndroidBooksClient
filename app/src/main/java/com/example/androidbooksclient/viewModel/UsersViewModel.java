package com.example.androidbooksclient.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.androidbooksclient.model.User;

import java.util.ArrayList;
import java.util.List;

public class UsersViewModel extends ViewModel {
    private MutableLiveData<List<User>> _users;
    private final MutableLiveData<User> _selectedUser = new MutableLiveData<User>();

    public MutableLiveData<List<User>> getUsers() {
        if (_users == null) {
            _users = new MutableLiveData<List<User>>();
            loadUsers();
        }
        return _users;
    }

    public LiveData<User> getSelected() {
        return _selectedUser;
    }
    public void select(User user) {
        _selectedUser.setValue(user);
    }

    private void loadUsers() {
        // load users from database
        List<User> users = new ArrayList<>();
    }
}
