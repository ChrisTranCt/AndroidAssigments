
package com.example.androidassigments;

import android.app.AlertDialog;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ListItemsActivity extends AppCompatActivity {

    private static final String ACTIVITY_NAME = "ListItemsActivity";
    private static final int CAMERA_REQUEST = 20;

    private ImageButton imageButton;
    private Switch switchButton;
    private CheckBox checkBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i(ACTIVITY_NAME, "onCreate() called");

        setContentView(R.layout.activity_list_items);

        imageButton = findViewById(R.id.imageButton);
        switchButton = findViewById(R.id.switchButton);
        checkBox = findViewById(R.id.checkBox);

        // Camera button
        imageButton.setOnClickListener(v -> {

            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivityForResult(intent, CAMERA_REQUEST);
            } else {
                print("No camera application available");
            }
        });

        // Switch listener
        switchButton.setOnCheckedChangeListener((buttonView, isChecked) -> {

            CharSequence text;
            int duration;

            if (isChecked) {
                text = "Switch is On";
                duration = Toast.LENGTH_SHORT;
            } else {
                text = "Switch is Off";
                duration = Toast.LENGTH_LONG;
            }

            Toast toast = Toast.makeText(this, text, duration);
            toast.show();
        });

        // Checkbox listener
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {

            if (isChecked) {

                AlertDialog.Builder builder =
                        new AlertDialog.Builder(ListItemsActivity.this);

                builder.setMessage("Do you want to finish this activity?")
                        .setTitle("Finish Activity")

                        .setPositiveButton("Yes",
                                (dialog, id) -> {

                                    Intent resultIntent = new Intent();

                                    resultIntent.putExtra(
                                            "Response",
                                            "Here is my response"
                                    );

                                    setResult(Activity.RESULT_OK, resultIntent);

                                    finish();
                                })

                        .setNegativeButton("No",
                                (dialog, id) -> {

                                    checkBox.setChecked(false);

                                })

                        .show();
            }
        });
    }

    // Reusable Toast method
    public void print(String message) {
        Toast.makeText(
                this,
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    // Handle camera result
    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CAMERA_REQUEST) {

            if (resultCode == Activity.RESULT_OK && data != null) {

                Bundle extras = data.getExtras();

                if (extras != null) {

                    Bitmap photo = (Bitmap) extras.get("data");

                    if (photo != null) {
                        imageButton.setImageBitmap(photo);
                    }
                }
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
