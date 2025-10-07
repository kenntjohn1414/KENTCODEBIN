package com.app.classroomapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class HomeActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

        TextView welcomeText = findViewById(R.id.welcomeText);
        MaterialButton logoutButton = findViewById(R.id.logoutButton);

        welcomeText.setText("Welcome to Home Page!");

        logoutButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, LoginformActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
