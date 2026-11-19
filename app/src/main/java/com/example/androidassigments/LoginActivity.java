
package com.example.androidassigments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private static final String ACTIVITY_NAME = "LoginActivity";

    private EditText emailInput;
    private EditText passwordInput;
    private Button nextButton;

    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i(ACTIVITY_NAME, "onCreate() called");

        setContentView(R.layout.activity_login);

        emailInput = findViewById(R.id.loginName);
        passwordInput = findViewById(R.id.password);
        nextButton = findViewById(R.id.nextButton);

        // Open SharedPreferences
        sharedPreferences = getSharedPreferences(
                "LoginPrefs", MODE_PRIVATE);

        // Load previously saved email
        String savedEmail = sharedPreferences.getString(
                "DefaultEmail", "email@domain.com");

        emailInput.setText(savedEmail);

        // Login button
        nextButton.setOnClickListener(v -> {

            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString();

            // Validate email
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailInput.setError("Enter a valid email address");
                return;
            }

            // Validate password
            if (password.trim().isEmpty()) {
                passwordInput.setError("Password cannot be empty");
                return;
            }

            // Save email to SharedPreferences
            SharedPreferences.Editor editor =
                    sharedPreferences.edit();

            editor.putString("DefaultEmail", email);
            editor.apply();

            // Launch MainActivity
            Intent intent = new Intent(
                    LoginActivity.this,
                    MainActivity.class);

            startActivity(intent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i(ACTIVITY_NAME, "onStart() called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i(ACTIVITY_NAME, "onResume() called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i(ACTIVITY_NAME, "onPause() called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i(ACTIVITY_NAME, "onStop() called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i(ACTIVITY_NAME, "onDestroy() called");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.i(ACTIVITY_NAME, "onSaveInstanceState() called");
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        Log.i(ACTIVITY_NAME, "onRestoreInstanceState() called");
    }
}
