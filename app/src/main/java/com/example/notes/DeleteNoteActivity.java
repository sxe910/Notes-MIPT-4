package com.example.notes;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class DeleteNoteActivity extends AppCompatActivity {

    private static final String TAG = "Notes";

    @Override
    protected  void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        Log.d(TAG, "DeleteNoteActivity: iškviestas DeleteNoteActivity ");
        setContentView(R.layout.activity_delete_note);

        SharedPreferences prefs = getSharedPreferences( "notes", MODE_PRIVATE);
        Spinner spinner = findViewById(R.id.spinner);
        Button delete = findViewById(R.id.delete);

        ArrayList<String> names = new ArrayList<>(prefs.getAll().keySet());
        spinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, names));
        Log.d(TAG, "DeleteNoteActivity: užrašų spinneri: " + names.size());

        delete.setOnClickListener(v -> {
            Log.d(TAG, "DeleteNoteActivity: paspaustas mygtukas ištrint ");
            if (spinner.getSelectedItem() != null) {
                prefs.edit().remove(spinner.getSelectedItem().toString()).apply();
                Log.d(TAG, "DeleteNoteActivity: ištrintas užrašas ");
            } else {
                Log.w(TAG, "DeleteNoteActivity: Nėra ką trinti ");
            }
            finish();
        });
    }
}
