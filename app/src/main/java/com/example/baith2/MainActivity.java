package com.example.baith2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnBai1, btnBai2, btnBai3, btnBai4, btnBai5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBai1 = findViewById(R.id.btnBai1);
        btnBai2 = findViewById(R.id.btnBai2);
        btnBai3 = findViewById(R.id.btnBai3);
        btnBai4 = findViewById(R.id.btnBai4);
        btnBai5 = findViewById(R.id.btnBai5);

        btnBai1.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai1Activity.class)));

        btnBai2.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai2Activity.class)));

        btnBai3.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai3Activity.class)));

        btnBai4.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai4Activity.class)));

        btnBai5.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, Bai5HomeActivity.class)));
    }
}