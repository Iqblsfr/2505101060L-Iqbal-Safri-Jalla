package com.example.modul_05;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CalculatorActivity extends AppCompatActivity {

    EditText inputNum1, inputNum2;
    Button btnAdd, btnSubtract, btnMultiply, btnDivide;
    TextView textResultCalc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        inputNum1 = findViewById(R.id.inputNum1);
        inputNum2 = findViewById(R.id.inputNum2);
        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);
        textResultCalc = findViewById(R.id.textResultCalc);

        btnAdd.setOnClickListener(v -> calculate("+"));
        btnSubtract.setOnClickListener(v -> calculate("-"));
        btnMultiply.setOnClickListener(v -> calculate("*"));
        btnDivide.setOnClickListener(v -> calculate("/"));
    }

    private void calculate(String operator) {
        String num1Str = inputNum1.getText().toString();
        String num2Str = inputNum2.getText().toString();

        if (num1Str.isEmpty() || num2Str.isEmpty()) {
            Toast.makeText(this,
                    "Masukkan kedua angka!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        double num1 = Double.parseDouble(num1Str);
        double num2 = Double.parseDouble(num2Str);
        double result = 0;
        String operation = "";

        switch (operator) {
            case "+":
                result = num1 + num2;
                operation = "Penjumlahan";
                break;
            case "-":
                result = num1 - num2;
                operation = "Pengurangan";
                break;
            case "*":
                result = num1 * num2;
                operation = "Perkalian";
                break;
            case "/":
                if (num2 == 0) {
                    Toast.makeText(this,
                            "Tidak bisa bagi dengan 0!",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                result = num1 / num2;
                operation = "Pembagian";
                break;
        }

        textResultCalc.setText(operation + ": " +
                String.format("%.2f", result));
    }
}
