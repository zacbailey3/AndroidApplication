package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.entity.Excursion;
import com.example.myapplication.data.entity.Vacation;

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

            if (updatedTitle.isEmpty() || updatedDate.isEmpty()) {
                Toast.makeText(ExcursionDetailActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Vacation vacation = db.vacationDAO().getVacationById(vacationId);

            if (vacation == null) {
                Toast.makeText(ExcursionDetailActivity.this, "Associated vacation not found", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!isDateWithinVacation(updatedDate, vacation.getStartDate(), vacation.getEndDate())) {
                Toast.makeText(ExcursionDetailActivity.this,
                        "Excursion date must be within the vacation dates (MM/dd/yyyy)",
                        Toast.LENGTH_LONG).show();
                return;
            }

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

    private boolean isDateWithinVacation(String excursionDate, String vacationStart, String vacationEnd) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        sdf.setLenient(false);

        try {
            Date excursion = sdf.parse(excursionDate);
            Date start = sdf.parse(vacationStart);
            Date end = sdf.parse(vacationEnd);

            return excursion != null && start != null && end != null &&
                    !excursion.before(start) && !excursion.after(end);

        } catch (ParseException e) {
            return false;
        }
    }

}