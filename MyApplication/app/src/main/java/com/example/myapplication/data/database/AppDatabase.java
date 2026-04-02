package com.example.myapplication.data.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.myapplication.data.dao.ExcursionDAO;
import com.example.myapplication.data.dao.VacationDAO;
import com.example.myapplication.data.entity.Excursion;
import com.example.myapplication.data.entity.Vacation;

@Database(entities = {Vacation.class, Excursion.class}, version = 1, exportSchema = false)

public abstract class AppDatabase extends RoomDatabase {
    public abstract VacationDAO vacationDAO();
    public abstract ExcursionDAO excursionDAO();

}
