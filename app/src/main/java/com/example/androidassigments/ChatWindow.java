
package com.example.androidassigments;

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

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ChatWindow extends AppCompatActivity {

    private static final String ACTIVITY_NAME = "ChatWindow";

    private ListView chatList;
    private EditText messageInput;
    private Button sendButton;

    private ArrayList<String> messages;
    private ChatAdapter messageAdapter;

    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_window);

        chatList = findViewById(R.id.chat_list);
        messageInput = findViewById(R.id.message_input);
        sendButton = findViewById(R.id.send_button);

        messages = new ArrayList<>();

        // Open the database
        ChatDatabaseHelper helper = new ChatDatabaseHelper(this);
        db = helper.getWritableDatabase();

        // Retrieve existing messages from the database
        Cursor cursor = db.query(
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

        cursor.close();

        // Create the adapter after loading messages
        messageAdapter = new ChatAdapter(this);
        chatList.setAdapter(messageAdapter);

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
                messages.add(message);

                messageAdapter.notifyDataSetChanged();

                messageInput.setText("");
            }
        });
    }

    @Override
    protected void onDestroy() {

        // Close the database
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
}
