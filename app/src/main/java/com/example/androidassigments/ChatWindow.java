package com.example.androidassigments;

import android.os.Bundle;
import android.content.Context;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ChatWindow extends AppCompatActivity {

    private ListView chatList;
    private EditText messageInput;
    private Button sendButton;

    private ArrayList<String> messages;
    private ChatAdapter messageAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_window);

        chatList = findViewById(R.id.chat_list);
        messageInput = findViewById(R.id.message_input);
        sendButton = findViewById(R.id.send_button);

        messages = new ArrayList<>();
        messageAdapter = new ChatAdapter(this);
        chatList.setAdapter(messageAdapter);

        sendButton.setOnClickListener(v -> {
            String message = messageInput.getText().toString().trim();

            if (!message.isEmpty()) {
                messages.add(message);
                messageAdapter.notifyDataSetChanged();
                messageInput.setText("");
            }
        });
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