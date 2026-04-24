package com.example.baith2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Bai5HomeActivity extends AppCompatActivity {

    Button btnSinhVien, btnGiangVien, btnMonHoc, btnThongKe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai5_home);

        btnSinhVien = findViewById(R.id.btnSinhVien);
        btnGiangVien = findViewById(R.id.btnGiangVien);
        btnMonHoc = findViewById(R.id.btnMonHoc);
        btnThongKe = findViewById(R.id.btnThongKe);

        btnSinhVien.setOnClickListener(v ->
                startActivity(new Intent(Bai5HomeActivity.this, Bai5StudentListActivity.class)));

        btnGiangVien.setOnClickListener(v ->
                Toast.makeText(this, "Chưa làm màn hình Giảng viên", Toast.LENGTH_SHORT).show());

        btnMonHoc.setOnClickListener(v ->
                Toast.makeText(this, "Chưa làm màn hình Môn học", Toast.LENGTH_SHORT).show());

        btnThongKe.setOnClickListener(v ->
                Toast.makeText(this, "Chưa làm màn hình Thống kê", Toast.LENGTH_SHORT).show());
    }
}