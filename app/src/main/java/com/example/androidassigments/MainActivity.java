
package com.example.androidassigments;

import android.os.Bundle;
import android.content.Intent;
import android.app.Activity;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String ACTIVITY_NAME = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i(ACTIVITY_NAME, "onCreate() called");

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        // Assignment 2-2: Launch ListItemsActivity
        Button nextButton = findViewById(R.id.im_a_button);

        nextButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ListItemsActivity.class);

            startActivityForResult(intent, 10);
        });

        // Existing Start Chat functionality
        Button startChatButton =
                findViewById(R.id.start_chat_button);

        startChatButton.setOnClickListener(v -> {
            Log.i(ACTIVITY_NAME, "User clicked Start Chat");

            Intent intent = new Intent(
                    MainActivity.this, ChatWindow.class);
            Log.i(ACTIVITY_NAME, "Launching ChatWindow");
            startActivity(intent);
        });

        // Existing Test Toolbar functionality
        Button testToolbarButton =
                findViewById(R.id.test_toolbar_button);

        testToolbarButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this, TestToolbar.class);

            startActivity(intent);
        });
    }

    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 10) {

            Log.i(ACTIVITY_NAME,
                    "Returned to MainActivity.onActivityResult");

            if (resultCode == Activity.RESULT_OK && data != null) {

                String messagePassed =
                        data.getStringExtra("Response");

                Toast.makeText(
                        this,
                        "ListItemsActivity passed: " + messagePassed,
                        Toast.LENGTH_LONG
                ).show();
            }
        }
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
