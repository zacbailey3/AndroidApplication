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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_detail);

        editExcursionTitle = findViewById(R.id.editExcursionTitle);
        editExcursionDate = findViewById(R.id.editExcursionDate);
        buttonSaveExcursion = findViewById(R.id.buttonSaveExcursion);

        vacationId = getIntent().getIntExtra("vacationId", -1);

        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "vacation_database")
                .allowMainThreadQueries()
                .build();

        buttonSaveExcursion.setOnClickListener(v -> {
            String title = editExcursionTitle.getText().toString().trim();
            String date = editExcursionDate.getText().toString().trim();

            Excursion excursion = new Excursion(title, date, vacationId);
            db.excursionDAO().insert(excursion);

            Toast.makeText(ExcursionDetailActivity.this, "Excursion saved", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}