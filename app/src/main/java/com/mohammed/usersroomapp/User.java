package com.mohammed.usersroomapp;
import android.graphics.Bitmap;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity()
public class User {
    @PrimaryKey(autoGenerate = true)
    private int userId;
    private String fullName;
    private String emial;

    private String password;

    public User(String fullName, String emial, String password, Bitmap photo) {
        this.fullName = fullName;
        this.emial = emial;
        this.password = password;
        this.photo = photo;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmial() {
        return emial;
    }

    public void setEmial(String emial) {
        this.emial = emial;
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Bitmap getPhoto() {
        return photo;
    }

    public void setPhoto(Bitmap photo) {
        this.photo = photo;
    }

    private Bitmap photo;

}



