package com.example.notes;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        EditText name = findViewById(R.id.name);
        EditText content = findViewById(R.id.content);
        Button save = findViewById(R.id.save);


        save.setOnClickListener(v -> {
            getSharedPreferences("notes",MODE_PRIVATE).edit()
                    .putString(name.getText().toString(), content.getText().toString())
                    .apply();
            finish(); //pridedam  name ir content prie sharedpreferences ir iseinam is pridejimo activity atgal i maina.
        });

    }


}
