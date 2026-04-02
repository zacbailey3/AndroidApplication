package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class VacationListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect this activity to your XML layout
        setContentView(R.layout.activity_vacation_list);

        // Find the button from XML
        Button addButton = findViewById(R.id.buttonAddVacation);

        // Set what happens when button is clicked
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Create intent to open new screen
                Intent intent = new Intent(VacationListActivity.this, VacationDetailActivity.class);

                // Start the new activity
                startActivity(intent);
            }
        });
    }
}