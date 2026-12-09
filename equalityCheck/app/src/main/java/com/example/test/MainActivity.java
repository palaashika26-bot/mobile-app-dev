package com.example.equalityCheck;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        EditText text1 = findViewById(R.id.text1Input);
        EditText text2 = findViewById(R.id.text2Input);
        Button submit = findViewById(R.id.submitButton);
        TextView display = findViewById(R.id.displayText);
        submit.setOnClickListener(v -> {
            String word1 = text1.getText().toString();
            String word2 = text2.getText().toString();

            if (word1.equals(word2)) {
                display.setText("Both words are equal");
            } else {
                display.setText("Both words are not equal");
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}