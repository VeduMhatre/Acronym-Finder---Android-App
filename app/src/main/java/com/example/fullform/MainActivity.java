package com.example.fullform;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private AcronymDBHelper dbHelper;
    private EditText editShort, editFull;
    private Button btnGet, btnShow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new AcronymDBHelper(this);

        editShort = findViewById(R.id.editShort);
        editFull = findViewById(R.id.editFull);
        btnGet = findViewById(R.id.btnGet);
        btnShow = findViewById(R.id.btnShow);

        btnGet.setOnClickListener(v -> {
            String randomAcronym = getRandomAcronym();
            if (randomAcronym != null) {
                editShort.setText(randomAcronym);
                editFull.setText("");  // Clear previous full form
                Toast.makeText(MainActivity.this, "Random acronym: " + randomAcronym, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "No acronyms found in database.", Toast.LENGTH_SHORT).show();
            }
        });

        btnShow.setOnClickListener(v -> {
            String acronym = editShort.getText().toString().trim().toUpperCase();
            if (acronym.isEmpty()) {
                Toast.makeText(MainActivity.this, "Click 'Get the Acronym' first!", Toast.LENGTH_SHORT).show();
                return;
            }
            String fullForm = getFullFormFromAcronym(acronym);
            editFull.setText(fullForm);
        });
    }

    private String getRandomAcronym() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        ArrayList<String> acronymList = new ArrayList<>();

        Cursor cursor = db.rawQuery("SELECT acronym FROM acronyms", null);
        if (cursor.moveToFirst()) {
            do {
                acronymList.add(cursor.getString(0));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        if (acronymList.size() > 0) {
            int randomIndex = new Random().nextInt(acronymList.size());
            return acronymList.get(randomIndex);
        } else {
            return null;
        }
    }

    private String getFullFormFromAcronym(String acronym) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String fullForm = "Not found";
        Cursor cursor = db.rawQuery("SELECT fullform FROM acronyms WHERE acronym = ?", new String[]{acronym});
        if (cursor.moveToFirst()) {
            fullForm = cursor.getString(0);
        }
        cursor.close();
        db.close();
        return fullForm;
    }
}
