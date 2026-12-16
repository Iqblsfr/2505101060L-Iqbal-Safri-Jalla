package com.example.modul_06_latihan;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ColorFragment extends Fragment {

    private int currentIndex = 0;
    private final int[] colorArray = {
            Color.parseColor("#FF6200EE"),
            Color.parseColor("#FF03DAC5"),
            Color.parseColor("#FFE91E63"),
            Color.parseColor("#FFFF9800"),
            Color.parseColor("#FF4CAF50"),
            Color.parseColor("#FF2196F3"),
            Color.parseColor("#FFF44336")
    };
    private final String[] colorNames = {
            "Ungu", "Teal", "Pink", "Oranye", "Hijau", "Biru", "Merah"
    };

    public ColorFragment() {
        super(R.layout.fragment_color);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        View colorView = view.findViewById(R.id.color_view);
        TextView title = view.findViewById(R.id.tv_color_title);
        Button btnChange = view.findViewById(R.id.btn_change_color);

        colorView.setBackgroundColor(colorArray[currentIndex]);
        title.setText("Warna: " + colorNames[currentIndex]);

        btnChange.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % colorArray.length;
            colorView.setBackgroundColor(colorArray[currentIndex]);
            title.setText("Warna: " + colorNames[currentIndex]);
        });
    }
}