package com.app.classroomapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // make sure your XML file is named activity_login.xml

        // Initialize views
        Button loginButton = findViewById(R.id.loginButton);

        // Login button click
        loginButton.setOnClickListener(v -> {
            // Here you can add your login logic, e.g., authentication
            Toast.makeText(LoginActivity.this, "Login button clicked", Toast.LENGTH_SHORT).show();

            // Example: Navigate to MainActivity after login
            Intent intent = new Intent(LoginActivity.this, LoginformActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
