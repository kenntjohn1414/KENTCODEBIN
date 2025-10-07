package com.app.classroomapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class LoginformActivity extends AppCompatActivity {

    private ImageView togglePasswordVisibility;
    private EditText emailEditText, passwordEditText;
    private boolean isPasswordVisible = false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginform); // ✅ make sure XML file is named activity_loginform.xml

        // Initialize views
        ImageView backArrow = findViewById(R.id.backArrow);
        togglePasswordVisibility = findViewById(R.id.togglePasswordVisibility);
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        MaterialButton loginButton = findViewById(R.id.loginButton);
        TextView forgotPassword = findViewById(R.id.forgotPassword);

        // 🔙 Back Arrow
        backArrow.setOnClickListener(v -> {
            Intent intent = new Intent(LoginformActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        // 👁️ Toggle Password Visibility
        togglePasswordVisibility.setOnClickListener(v -> {
            if (isPasswordVisible) {
                passwordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                togglePasswordVisibility.setImageResource(android.R.drawable.ic_menu_view);
                isPasswordVisible = false;
            } else {
                passwordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                togglePasswordVisibility.setImageResource(android.R.drawable.ic_secure);
                isPasswordVisible = true;
            }
            passwordEditText.setSelection(passwordEditText.getText().length());
        });

        loginButton.setOnClickListener(v -> {
            String email = emailEditText.getText().toString().trim();
            String password = passwordEditText.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginformActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else if (email.equals("kent@email.com") && password.equals("12345")) {
                Toast.makeText(LoginformActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LoginformActivity.this, HomeActivity.class);
                startActivity(intent);
                finish(); // prevents going back to login
            } else {
                Toast.makeText(LoginformActivity.this, "Invalid email or password", Toast.LENGTH_SHORT).show();
            }
        });

        forgotPassword.setOnClickListener(v ->
                Toast.makeText(LoginformActivity.this, "Forgot Password feature coming soon", Toast.LENGTH_SHORT).show()
        );
    }
}
