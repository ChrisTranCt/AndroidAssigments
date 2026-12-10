
package com.example.androidassigments;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

public class MessageDetails extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_message_details);

        // Get the information passed from ChatWindow
        Bundle detailBundle = getIntent().getExtras();

        // Create the Fragment for the phone
        MessageFragment detailFragment =
                new MessageFragment(null);

        // Pass the selected message information
        detailFragment.setArguments(detailBundle);

        // Load the Fragment into the FrameLayout
        FragmentTransaction detailTransaction =
                getSupportFragmentManager().beginTransaction();

        detailTransaction.replace(
                R.id.message_details_container,
                detailFragment
        );

        detailTransaction.commit();
    }
}
