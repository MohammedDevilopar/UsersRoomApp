package com.mohammed.usersroomapp;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;

public class MyRepository {

    private UserDao userDao;

    public MyRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        userDao = db.userDao();
    }

    void insertUser(User user) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            userDao.insertUser(user);
        });
    }

    LiveData<List<User>> getAllUsers() {
        return userDao.getAllUsers();
    }
}