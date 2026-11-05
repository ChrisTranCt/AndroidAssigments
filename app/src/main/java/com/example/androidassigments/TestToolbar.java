package com.example.androidassigments;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import com.example.androidassigments.databinding.ActivityTestToolbarBinding;
import androidx.appcompat.app.AlertDialog;
import android.content.DialogInterface;
public class TestToolbar extends AppCompatActivity {

    private ActivityTestToolbarBinding binding;
    private String snackbarMessage = "You selected item 1";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        binding = ActivityTestToolbarBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Connect the toolbar to the activity
        setSupportActionBar(binding.toolbar);

        // Floating action button Snackbar
        binding.fab.setOnClickListener(view ->
                Snackbar.make(view, "Welcome to the Toolbar Activity!",
                        Snackbar.LENGTH_LONG).show()
        );
    }

    // Create the toolbar menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.toolbar_menu, menu);

        return true;
    }

    // Respond when a toolbar item is selected
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.action_one) {

            Snackbar.make(binding.getRoot(),
                    snackbarMessage,
                    Snackbar.LENGTH_LONG).show();

            return true;

        } else if (id == R.id.action_two) {

            AlertDialog.Builder builder = new AlertDialog.Builder(this);

            builder.setTitle(R.string.dialog_title);

            builder.setPositiveButton(R.string.dialog_yes,
                    (dialog, which) -> finish());

            builder.setNegativeButton(R.string.dialog_no,
                    (dialog, which) -> dialog.dismiss());

            builder.create().show();

            return true;

        } else if (id == R.id.action_three) {

            android.view.View dialogView = getLayoutInflater()
                    .inflate(R.layout.dialog_message, null);

            android.widget.EditText messageInput =
                    dialogView.findViewById(R.id.messageInput);

            AlertDialog.Builder messageBuilder =
                    new AlertDialog.Builder(this);

            messageBuilder.setTitle("Change Snackbar Message");

            messageBuilder.setView(dialogView);

            messageBuilder.setPositiveButton("OK", (dialog, which) -> {

                String newMessage = messageInput.getText().toString().trim();

                if (!newMessage.isEmpty()) {
                    snackbarMessage = newMessage;
                }
            });

            messageBuilder.setNegativeButton("Cancel",
                    (dialog, which) -> dialog.dismiss());

            messageBuilder.show();

            return true;

        } else if (id == R.id.action_about) {

            Toast.makeText(this, "Version 1.0, by Chris Tran",
                    Toast.LENGTH_LONG).show();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}