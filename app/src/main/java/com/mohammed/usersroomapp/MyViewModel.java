package com.mohammed.usersroomapp;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.List;

public class MyViewModel extends AndroidViewModel {

    private MyRepository repository;

    public MyViewModel(@NonNull Application application) {
        super(application);
        repository = new MyRepository(application);
    }

    public void insertUser(User user) {
        repository.insertUser(user);
    }

    public LiveData<List<User>> getAllUsers() {
        return repository.getAllUsers();
    }
}