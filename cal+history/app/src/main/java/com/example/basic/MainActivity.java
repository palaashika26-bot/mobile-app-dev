
package com.example.basic;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    Button button1, button2, button3, button4;
    TextView result, history;

    // ArrayList to store history
    ArrayList<String> historyList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);

        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);

        result = findViewById(R.id.result);
        history = findViewById(R.id.history);

        // Addition
        button1.setOnClickListener(v -> {
            int a = Integer.parseInt(num1.getText().toString());
            int b = Integer.parseInt(num2.getText().toString());

            int res = a + b;

            result.setText("result:" + res);

            historyList.add(a + " + " + b + " = " + res);
            history.setText("History:\n" + historyList);
        });

        // Subtraction
        button2.setOnClickListener(v -> {
            int a = Integer.parseInt(num1.getText().toString());
            int b = Integer.parseInt(num2.getText().toString());

            int res = a - b;

            result.setText("result:" + res);

            historyList.add(a + " - " + b + " = " + res);
            history.setText("History:\n" + historyList);
        });

        // Multiplication
        button3.setOnClickListener(v -> {
            int a = Integer.parseInt(num1.getText().toString());
            int b = Integer.parseInt(num2.getText().toString());

            int res = a * b;

            result.setText("result:" + res);

            historyList.add(a + " * " + b + " = " + res);
            history.setText("History:\n" + historyList);
        });

        // Division
        button4.setOnClickListener(v -> {
            int a = Integer.parseInt(num1.getText().toString());
            int b = Integer.parseInt(num2.getText().toString());

            if (b == 0) {
                result.setText("Cannot divide by zero");
                return;
            }

            int res = a / b;

            result.setText("result:" + res);

            historyList.add(a + " / " + b + " = " + res);
            history.setText("History:\n" + historyList);
        });
    }
}
