package com.example.androidassigments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MessageFragment extends Fragment {

    private ChatWindow chatWindow;

    // Default constructor required by Android
    public MessageFragment() {
    }

    // Constructor used when displaying the Fragment on a tablet
    public MessageFragment(ChatWindow chatWindow) {
        this.chatWindow = chatWindow;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // Inflate the Fragment layout
        View view = inflater.inflate(
                R.layout.fragment_message,
                container,
                false
        );

        // Get the message information from the Bundle
        Bundle bundle = getArguments();

        if (bundle != null) {

            String message = bundle.getString("message");
            long messageId = bundle.getLong("messageId");

            // Find the TextViews
            TextView messageText =
                    view.findViewById(R.id.message_detail_text);

            TextView messageIdText =
                    view.findViewById(R.id.message_detail_id);

            // Display the message and its database ID
            messageText.setText(message);
            messageIdText.setText("Message ID: " + messageId);

            // Find the Delete button
            Button deleteButton =
                    view.findViewById(R.id.delete_message_button);

            deleteButton.setOnClickListener(v -> {

                if (chatWindow != null) {

                    // Delete the selected message from the database
                    chatWindow.removeStoredMessage(messageId);

                    // Remove the message details Fragment
                    getParentFragmentManager()
                            .beginTransaction()
                            .remove(MessageFragment.this)
                            .commit();

                } else {

                    // Return the selected message ID to the parent Activity
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("messageId", messageId);

                    getActivity().setResult(
                            ChatWindow.MESSAGE_REMOVED,
                            resultIntent
                    );

                    // Close the message details Activity
                    getActivity().finish();
                }
            });
        }

        return view;
    }
}
