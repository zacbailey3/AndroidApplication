package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.entity.Excursion;

public class ExcursionDetailActivity extends AppCompatActivity {

    private EditText editExcursionTitle;
    private EditText editExcursionDate;
    private Button buttonSaveExcursion;
    private AppDatabase db;
    private int vacationId;
    private Button buttonDeleteExcursion;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_detail);

        editExcursionTitle = findViewById(R.id.editExcursionTitle);
        editExcursionDate = findViewById(R.id.editExcursionDate);
        buttonSaveExcursion = findViewById(R.id.buttonSaveExcursion);
        buttonDeleteExcursion = findViewById(R.id.buttonDeleteExcursion);

        vacationId = getIntent().getIntExtra("vacationId", -1);

        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "vacation_database")
                .allowMainThreadQueries()
                .build();

        //excursion data
        int excursionId = getIntent().getIntExtra("excursionId", -1);
        String title = getIntent().getStringExtra("title");
        String date = getIntent().getStringExtra("date");

        if (excursionId != -1) {
            editExcursionTitle.setText(title);
            editExcursionDate.setText(date);
        }

        buttonSaveExcursion.setOnClickListener(v -> {
            String updatedTitle = editExcursionTitle.getText().toString().trim();
            String updatedDate = editExcursionDate.getText().toString().trim();

            if (excursionId == -1) {
                Excursion excursion = new Excursion(updatedTitle, updatedDate, vacationId);
                db.excursionDAO().insert(excursion);
                Toast.makeText(ExcursionDetailActivity.this, "Excursion saved", Toast.LENGTH_SHORT).show();
            } else {
                Excursion excursion = new Excursion(updatedTitle, updatedDate, vacationId);
                excursion.setId(excursionId);
                db.excursionDAO().update(excursion);
                Toast.makeText(ExcursionDetailActivity.this, "Excursion updated", Toast.LENGTH_SHORT).show();
            }

            finish();
        });

        buttonDeleteExcursion.setOnClickListener(v -> {
            if (excursionId != -1) {
                Excursion excursion = new Excursion(
                        editExcursionTitle.getText().toString().trim(),
                        editExcursionDate.getText().toString().trim(),
                        vacationId
                );
                excursion.setId(excursionId);

                db.excursionDAO().delete(excursion);

                Toast.makeText(ExcursionDetailActivity.this, "Excursion deleted", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

    }
}