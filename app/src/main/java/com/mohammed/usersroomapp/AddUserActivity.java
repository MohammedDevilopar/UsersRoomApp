package com.mohammed.usersroomapp;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.mohammed.usersroomapp.databinding.ActivityAddUserBinding;

import java.io.InputStream;

public class AddUserActivity extends AppCompatActivity {

    private ActivityAddUserBinding binding;
    private MyViewModel myViewModel;
    private Bitmap selectedBitmap = null;


    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    try {
                        InputStream inputStream = getContentResolver().openInputStream(uri);
                        Bitmap originalBitmap = BitmapFactory.decodeStream(inputStream);
                        // تصغير أبعاد الصورة لـ 300x300 لتناسب قاعدة بيانات Room بسلاسة
                        selectedBitmap = Bitmap.createScaledBitmap(originalBitmap, 300, 300, true);
                        binding.ivUserPhoto.setPadding(0, 0, 0, 0);
                        binding.ivUserPhoto.setImageBitmap(selectedBitmap);
                    } catch (Exception e) {
                        Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddUserBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        myViewModel = new ViewModelProvider(this).get(MyViewModel.class);

        // فتح الاستوديو عند الضغط على الزر أو الصورة
        binding.btnSelectPhoto.setOnClickListener(v -> pickImageLauncher.launch("image/*"));
        binding.ivUserPhoto.setOnClickListener(v -> pickImageLauncher.launch("image/*"));

        // زر الحفظ
        binding.btnSaveUser.setOnClickListener(v -> saveUserToDatabase());
    }

    private void saveUserToDatabase() {
        String name = binding.etFullName.getText().toString().trim();
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedBitmap == null) {
            Toast.makeText(this, "Please select a photo", Toast.LENGTH_SHORT).show();
            return;
        }

        // إنشاء كائن User وإرساله للـ ViewModel ليحفظه في Room
        User newUser = new User(name, email, password, selectedBitmap);
        myViewModel.insertUser(newUser);

        Toast.makeText(this, "User Saved Successfully!", Toast.LENGTH_SHORT).show();
        finish(); // إغلاق الشاشة والعودة للشاشة الرئيسية
    }
}