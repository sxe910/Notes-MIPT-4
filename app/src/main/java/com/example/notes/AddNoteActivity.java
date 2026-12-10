package com.example.notes;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    private static final String TAG = "Notes";


    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
        Log.d(TAG, "AddNoteActivity: AddNoteActivity iskviestas ");
        EditText name = findViewById(R.id.name);
        EditText content = findViewById(R.id.content);
        Button save = findViewById(R.id.save);


        save.setOnClickListener(v -> {
            String nameText = name.getText().toString().trim();
            String contentText = content.getText().toString().trim();
            SharedPreferences prefs = getSharedPreferences("notes",MODE_PRIVATE);
            Log.d(TAG, "AddNoteActivity: išsaugoti mygtukas paspaustas ");
            if (nameText.isEmpty()) {
                Log.d(TAG, "AddNoteActivity: Tuščias pavadinimas");
                name.setError("Įveskite pavadinimą");
                return;
            }
            if (nameText.length() > 30) {
                Log.d(TAG, "AddNoteActivity: Pavadinimas per ilgas ");
                name.setError("Pavadinimas per ilgas (daugiausia 30 simbolių)");
                return;
            }
            if (prefs.contains(nameText)) {
                Log.d(TAG, "AddNoteActivity: jau egzistuojantis užrašas su tokiu pavadinimu ");
                name.setError("Užrašas tokiu pavadinimu jau yra");
                return;
            }
            if (contentText.isEmpty()) {
                Log.d(TAG, "AddNoteActivity: Įrašo turinys tuščias ");
                content.setError("Įveskite turinį");
                return;
            }


            prefs.edit()
                    .putString(name.getText().toString(), content.getText().toString())
                    .apply();
            Log.d(TAG, "AddNoteActivity: Irašas išsaugotas ");
            finish(); //pridedam  name ir content prie sharedpreferences ir iseinam is pridejimo activity atgal i maina.
        });

    }


}
