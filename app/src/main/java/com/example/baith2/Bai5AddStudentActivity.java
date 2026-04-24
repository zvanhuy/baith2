package com.example.baith2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Bai5AddStudentActivity extends AppCompatActivity {

    Button btnSave, btnCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai5_add_student);

        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        btnSave.setOnClickListener(v ->
                Toast.makeText(this, "Đã lưu sinh viên (demo UI)", Toast.LENGTH_SHORT).show());

        btnCancel.setOnClickListener(v -> finish());
    }
}