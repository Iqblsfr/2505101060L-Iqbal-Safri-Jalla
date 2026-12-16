package com.example.modul_05;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnOpenSecond;
    Button btnOpenBrowser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===== EXPLICIT INTENT =====
        btnOpenSecond = findViewById(R.id.btnOpenSecond);

        btnOpenSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Explicit Intent ke SecondActivity
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                startActivity(intent);
            }
        });

        // ===== IMPLICIT INTENT =====
        btnOpenBrowser = findViewById(R.id.btnOpenBrowser);

        btnOpenBrowser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Implicit Intent untuk membuka browser
                Intent intent = new Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.unipma.ac.id"));
                startActivity(intent);
            }
        });

        // KALKULATOR LUAS LINGKARAN
        Button btnCircleArea = findViewById(R.id.btnCircleArea);
        btnCircleArea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,
                        CircleAreaActivity.class);
                startActivity(intent);
            }
        });

        // KALKULATOR LENGKAP
        Button btnCalculator = findViewById(R.id.btnCalculator);
        btnCalculator.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,
                        CalculatorActivity.class);
                startActivity(intent);
            }
        });
    }
}