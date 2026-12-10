package com.example.notes;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    public static final String PREFS_NAME = "notes";
    private static final String TAG = "Notes";

    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        Log.d(TAG, "MainActivity: iškviestas");
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listView);
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "MainActivity: resume (onResume() )");
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        ArrayList<String> notes = new ArrayList<>();
        for (Map.Entry<String, ?> note : prefs.getAll().entrySet()){
            notes.add(note.getKey() + ": " + note.getValue());
        }
        listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, notes));
        Log.d(TAG, "MainActivity: Užkrauta užrašų: " + notes.size());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){ //mano meniu parinktys
        Log.d(TAG, "MainActivity: Meniu iškviestas");
        menu.add(R.string.menu_add);
        menu.add(R.string.menu_delete);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        Log.d(TAG, "MainActivity: Pasirinktas meniu itemas ");
        if (item.getTitle().equals("Sukurti")) {
            startActivity(new Intent(this, AddNoteActivity.class));
        } else {
            startActivity(new Intent(this, DeleteNoteActivity.class));
        }
        return true;
    }

}