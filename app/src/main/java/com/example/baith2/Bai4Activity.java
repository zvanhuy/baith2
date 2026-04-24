package com.example.baith2;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class Bai4Activity extends AppCompatActivity {

    Button btnThongTin, btnLichSu, btnCaiDat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai4);

        btnThongTin = findViewById(R.id.btnThongTin);
        btnLichSu = findViewById(R.id.btnLichSu);
        btnCaiDat = findViewById(R.id.btnCaiDat);

        loadFragment(new ThongTinFragment());

        btnThongTin.setOnClickListener(v -> loadFragment(new ThongTinFragment()));
        btnLichSu.setOnClickListener(v -> loadFragment(new LichSuFragment()));
        btnCaiDat.setOnClickListener(v -> loadFragment(new CaiDatFragment()));
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}