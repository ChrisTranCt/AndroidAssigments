
package com.example.androidassigments;
import android.content.Intent;
import android.os.Bundle;
import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.content.res.Configuration;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ChatWindow extends AppCompatActivity {
    private boolean useTwoPaneLayout;
    private static final String ACTIVITY_NAME = "ChatWindow";
    private static final int MESSAGE_DETAILS_REQUEST = 21;
    public static final int MESSAGE_REMOVED = 22;
    private ListView chatList;
    private EditText messageInput;
    private Button sendButton;
    private boolean isTablet;
    private ArrayList<String> messages;
    private ChatAdapter messageAdapter;
    private SQLiteDatabase db;
    private Cursor cursor;
    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_window);
        setContentView(R.layout.activity_chat_window);

        isTablet = findViewById(
                R.id.message_details_container
        ) != null;
        useTwoPaneLayout = isTablet
                && getResources().getConfiguration().orientation
                == android.content.res.Configuration.ORIENTATION_LANDSCAPE;
        chatList = findViewById(R.id.chat_list);
        chatList = findViewById(R.id.chat_list);
        messageInput = findViewById(R.id.message_input);
        sendButton = findViewById(R.id.send_button);

        messages = new ArrayList<>();

        // Open the database
        ChatDatabaseHelper helper = new ChatDatabaseHelper(this);
        db = helper.getWritableDatabase();

        // Retrieve existing messages from the database
         cursor = db.query(
                ChatDatabaseHelper.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                null
        );

        Log.i(ACTIVITY_NAME, "Cursor's column count = "
                + cursor.getColumnCount());
        Log.i("ChatWindow", "onCreate was called");

        // Print the names of all columns
        for (int i = 0; i < cursor.getColumnCount(); i++) {
            Log.i(ACTIVITY_NAME, "Column name: "
                    + cursor.getColumnName(i));
        }

        // Read messages from the cursor
        if (cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {

                String message = cursor.getString(
                        cursor.getColumnIndexOrThrow(
                                ChatDatabaseHelper.KEY_MESSAGE
                        )
                );

                Log.i(ACTIVITY_NAME, "SQL MESSAGE: " + message);

                messages.add(message);

                cursor.moveToNext();
            }
        }



        // Create the adapter after loading messages
        messageAdapter = new ChatAdapter(this);
        chatList.setAdapter(messageAdapter);
        chatList.setOnItemClickListener((parent, view, position, id) -> {

            // Get the selected message and its database ID
            String chosenMessage = messageAdapter.getItem(position);
            long chosenMessageId = id;

            // Package the selected message information
            Bundle detailBundle = new Bundle();
            detailBundle.putString("message", chosenMessage);
            detailBundle.putLong("messageId", chosenMessageId);

            if (useTwoPaneLayout) {

                // Create the Fragment for the tablet
                MessageFragment detailFragment =
                        new MessageFragment(this);

                detailFragment.setArguments(detailBundle);

                // Display the Fragment beside the chat list
                androidx.fragment.app.FragmentTransaction detailTransaction =
                        getSupportFragmentManager().beginTransaction();

                detailTransaction.replace(
                        R.id.message_details_container,
                        detailFragment
                );

                detailTransaction.commit();

            } else {

                // Open the details Activity on a phone
                Intent detailIntent = new Intent(
                        ChatWindow.this,
                        MessageDetails.class
                );

                detailIntent.putExtras(detailBundle);

                startActivityForResult(
                        detailIntent,
                        MESSAGE_DETAILS_REQUEST
                );
            }
        });
        // Send button listener
        sendButton.setOnClickListener(v -> {

            String message = messageInput.getText().toString().trim();

            if (!message.isEmpty()) {

                // Insert the message into the database
                ContentValues values = new ContentValues();
                values.put(ChatDatabaseHelper.KEY_MESSAGE, message);

                db.insert(
                        ChatDatabaseHelper.TABLE_NAME,
                        null,
                        values
                );

                // Add the message to the ArrayList
                refreshMessages();

                messageInput.setText("");
            }
        });
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == MESSAGE_DETAILS_REQUEST
                && resultCode == MESSAGE_REMOVED
                && data != null) {

            long chosenMessageId = data.getLongExtra("messageId", -1);

            if (chosenMessageId != -1) {
                removeStoredMessage(chosenMessageId);
            }
        }
    }
    @Override
    protected void onDestroy() {

        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }

        if (db != null && db.isOpen()) {
            db.close();
        }

        super.onDestroy();
    }

    private class ChatAdapter extends ArrayAdapter<String> {

        public ChatAdapter(Context ctx) {
            super(ctx, 0);
        }

        @Override
        public int getCount() {
            return messages.size();
        }

        @Override
        public String getItem(int position) {
            return messages.get(position);
        }
        @Override
        public long getItemId(int position) {

            cursor.moveToPosition(position);

            return cursor.getLong(
                    cursor.getColumnIndexOrThrow(
                            ChatDatabaseHelper.KEY_ID
                    )
            );
        }
        @Override
        public boolean hasStableIds() {
            return true;
        }
        @Override
        public View getView(int position, View convertView,
                            android.view.ViewGroup parent) {

            android.view.LayoutInflater inflater =
                    ChatWindow.this.getLayoutInflater();

            View result;

            if (position % 2 == 0) {
                result = inflater.inflate(
                        R.layout.chat_row_incoming, parent, false);
            } else {
                result = inflater.inflate(
                        R.layout.chat_row_outgoing, parent, false);
            }

            TextView messageText = result.findViewById(R.id.message_text);
            messageText.setText(getItem(position));

            return result;
        }

    }
    private void refreshMessages() {

        // Close the old cursor
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }

        // Clear existing messages
        messages.clear();

        // Query the database again
        cursor = db.query(
                ChatDatabaseHelper.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                null
        );

        // Load messages into the ArrayList
        if (cursor.moveToFirst()) {

            do {
                String message = cursor.getString(
                        cursor.getColumnIndexOrThrow(
                                ChatDatabaseHelper.KEY_MESSAGE
                        )
                );

                messages.add(message);

            } while (cursor.moveToNext());
        }

        // Update the ListView
        messageAdapter.notifyDataSetChanged();
    }

    public void removeStoredMessage(long chosenMessageId) {

        // Delete the selected message using its database ID.
        db.delete(
                ChatDatabaseHelper.TABLE_NAME,
                ChatDatabaseHelper.KEY_ID + "=?",
                new String[]{String.valueOf(chosenMessageId)}
        );

        // Refresh the message list after deletion.
        refreshMessages();
    }

}
