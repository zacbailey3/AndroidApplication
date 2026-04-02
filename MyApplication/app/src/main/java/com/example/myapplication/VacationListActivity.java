package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.entity.Vacation;

import java.util.ArrayList;
import java.util.List;

public class VacationListActivity extends AppCompatActivity {

    private Button addButton;
    private ListView vacationListView;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_list);

        addButton = findViewById(R.id.buttonAddVacation);
        vacationListView = findViewById(R.id.vacationListView);

        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "vacation_database")
                .allowMainThreadQueries()
                .build();

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationListActivity.this, VacationDetailActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadVacations();
    }

    private void loadVacations() {
        List<Vacation> vacations = db.vacationDAO().getAllVacations();
        List<String> vacationDisplayList = new ArrayList<>();

        for (Vacation vacation : vacations) {
            vacationDisplayList.add(vacation.getTitle() + " - " + vacation.getHotel());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                vacationDisplayList
        );

        vacationListView.setAdapter(adapter);
    }
}