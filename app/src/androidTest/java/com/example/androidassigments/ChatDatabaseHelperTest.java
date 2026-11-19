
package com.example.androidassigments;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class ChatDatabaseHelperTest {

    private Context context;

    @Before
    public void setUp() {
        context = InstrumentationRegistry
                .getInstrumentation()
                .getTargetContext();

        // Start each test with a fresh database
        context.deleteDatabase(ChatDatabaseHelper.DATABASE_NAME);
    }

    @Test
    public void testDatabaseCreationAndMessageInsertion() {

        // Create and open database
        ChatDatabaseHelper helper = new ChatDatabaseHelper(context);
        SQLiteDatabase db = helper.getWritableDatabase();

        assertTrue(db.isOpen());

        // Insert a test message
        ContentValues values = new ContentValues();
        values.put(ChatDatabaseHelper.KEY_MESSAGE, "Test message");

        long result = db.insert(
                ChatDatabaseHelper.TABLE_NAME,
                null,
                values
        );

        // Confirm insertion succeeded
        assertTrue(result != -1);

        // Retrieve the message
        Cursor cursor = db.query(
                ChatDatabaseHelper.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                null
        );

        assertEquals(1, cursor.getCount());

        assertTrue(cursor.moveToFirst());

        String retrievedMessage = cursor.getString(
                cursor.getColumnIndexOrThrow(
                        ChatDatabaseHelper.KEY_MESSAGE
                )
        );

        assertEquals("Test message", retrievedMessage);

        // Close resources
        cursor.close();
        db.close();
        helper.close();
    }

    @Test
    public void testMultipleMessages() {

        ChatDatabaseHelper helper = new ChatDatabaseHelper(context);
        SQLiteDatabase db = helper.getWritableDatabase();

        // Insert three messages
        String[] testMessages = {
                "Hello",
                "How are you?",
                "Testing multiple messages"
        };

        for (String message : testMessages) {

            ContentValues values = new ContentValues();
            values.put(ChatDatabaseHelper.KEY_MESSAGE, message);

            long result = db.insert(
                    ChatDatabaseHelper.TABLE_NAME,
                    null,
                    values
            );

            assertTrue(result != -1);
        }

        // Check the number of messages
        Cursor cursor = db.query(
                ChatDatabaseHelper.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                null
        );

        assertEquals(3, cursor.getCount());

        cursor.close();
        db.close();
        helper.close();
    }

    @Test
    public void testMessagePersistenceAfterReopeningDatabase() {

        // Open database and insert a message
        ChatDatabaseHelper helper = new ChatDatabaseHelper(context);
        SQLiteDatabase db = helper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(
                ChatDatabaseHelper.KEY_MESSAGE,
                "Persistent message"
        );

        long result = db.insert(
                ChatDatabaseHelper.TABLE_NAME,
                null,
                values
        );

        assertTrue(result != -1);

        // Close the database
        db.close();
        helper.close();

        // Reopen the same database
        ChatDatabaseHelper newHelper =
                new ChatDatabaseHelper(context);

        SQLiteDatabase reopenedDb =
                newHelper.getReadableDatabase();

        // Retrieve the previously inserted message
        Cursor cursor = reopenedDb.query(
                ChatDatabaseHelper.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                null
        );

        assertEquals(1, cursor.getCount());

        assertTrue(cursor.moveToFirst());

        String retrievedMessage = cursor.getString(
                cursor.getColumnIndexOrThrow(
                        ChatDatabaseHelper.KEY_MESSAGE
                )
        );

        assertEquals("Persistent message", retrievedMessage);

        // Close resources
        cursor.close();
        reopenedDb.close();
        newHelper.close();
    }

}
