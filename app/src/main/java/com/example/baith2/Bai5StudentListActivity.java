package com.example.baith2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Bai5StudentListActivity extends AppCompatActivity {

    Button btnAddStudent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai5_student_list);

        btnAddStudent = findViewById(R.id.btnAddStudent);

        btnAddStudent.setOnClickListener(v ->
                startActivity(new Intent(Bai5StudentListActivity.this, Bai5AddStudentActivity.class)));
    }
}