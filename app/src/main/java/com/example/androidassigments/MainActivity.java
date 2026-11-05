
package com.example.androidassigments;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.util.Log;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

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

        Button button = findViewById(R.id.my_button);

        button.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this, LoginActivity.class);
            startActivity(intent);
        });
        Button startChatButton = findViewById(R.id.start_chat_button);

        startChatButton.setOnClickListener(v -> {
            Log.i("MainActivity", "User clicked Start Chat");

            Intent intent = new Intent(MainActivity.this, ChatWindow.class);
            startActivity(intent);
        });
        Button testToolbarButton = findViewById(R.id.test_toolbar_button);

        testToolbarButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TestToolbar.class);
            startActivity(intent);
        });
    }
}
