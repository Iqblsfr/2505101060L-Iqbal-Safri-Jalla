//package com.example.modul_02;
//
//import android.annotation.SuppressLint;
//import android.os.Bundle;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.graphics.Insets;
//import androidx.core.view.ViewCompat;
//import androidx.core.view.WindowInsetsCompat;
//
//public class MainActivity extends AppCompatActivity {
//
//    @SuppressLint("MissingInflatedId")
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        // setContentView(R.layout.activity_main);
//        setContentView(R.layout.relative_layout);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity_main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//    }
//}


//package com.example.modul_02;
//
//import android.app.Activity;
//import android.os.Bundle;
//import android.widget.Button;
//import android.widget.EditText;
//import android.widget.Toast;
//
//public class MainActivity extends Activity {
//
//    private EditText entry;
//    private Button ok;
//    private Button cancel;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//
//        setContentView(R.layout.relative_layout);
//
//        entry = findViewById(R.id.entry);
//        ok = findViewById(R.id.ok);
//        cancel = findViewById(R.id.cancel);
//
//        ok.setOnClickListener(v -> {
//            String input = entry.getText().toString().trim();
//
//            Toast.makeText(
//                    MainActivity.this,
//                    "Input: " + input,
//                    Toast.LENGTH_SHORT
//            ).show();
//        });
//
//        cancel.setOnClickListener(v -> {
//            entry.setText("");
//        });
//    }
//}


package com.example.modul_02;

//import android.support.v7.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.GridView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.gridview);

        GridView gridView = (GridView) findViewById(R.id.grid_view);

        // Instance of ImageAdapter Class
        gridView.setAdapter(new ImageAdapter(this));
    }
}
