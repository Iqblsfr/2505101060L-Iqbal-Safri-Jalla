package com.example.modul_06_latihan;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivityTugas extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_tugas);

        Button btnColor = findViewById(R.id.btn_color);
        Button btnDynamic = findViewById(R.id.btn_dynamic);

        // Tampilkan ColorFragment saat pertama kali
        if (savedInstanceState == null) {
            showFragment(new ColorFragment());
        }

        btnColor.setOnClickListener(v -> showFragment(new ColorFragment()));
        btnDynamic.setOnClickListener(v -> showFragment(new DynamicFragment()));
    }

    private void showFragment(androidx.fragment.app.Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragment_container_view, fragment)
                .addToBackStack(null)
                .commit();
    }
}