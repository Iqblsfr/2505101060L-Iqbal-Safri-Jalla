package com.example.modul_06_latihan;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DynamicFragment extends Fragment {

    private int counter = 1;

    public DynamicFragment() {
        super(R.layout.fragment_dynamic);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        EditText inputTitle = view.findViewById(R.id.input_title);
        Button btnAdd = view.findViewById(R.id.btn_add_fragment);
        LinearLayout container = view.findViewById(R.id.fragment_list_container);

        btnAdd.setOnClickListener(v -> {
            String title = inputTitle.getText().toString();
            if (title.isEmpty()) {
                title = "Fragment #" + counter;
            }
            addDynamicItem(container, title);
            inputTitle.setText("");
            counter++;
            Toast.makeText(requireContext(),
                    "Fragment ditambahkan: " + title,
                    Toast.LENGTH_SHORT).show();
        });
    }

    private void addDynamicItem(LinearLayout parent, String title) {
        TextView tv = new TextView(requireContext());
        tv.setText("📌 " + title);
        tv.setTextSize(16);
        tv.setTextColor(0xFFFFFFFF);
        tv.setPadding(24, 24, 24, 24);
        tv.setBackgroundColor(0xFF0F3460);

        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 8, 0, 8);
        tv.setLayoutParams(lp);

        parent.addView(tv);
    }
}