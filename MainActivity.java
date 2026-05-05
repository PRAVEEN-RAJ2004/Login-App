package com.example.myfirstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declare UI components
    private EditText etName;
    private Button btnGreet;
    private Button btnClear;
    private TextView tvMessage;
    private TextView tvCounter;
    private int clickCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Link this activity to the XML layout
        setContentView(R.layout.activity_main);

        // Initialize views by finding them by ID
        etName     = findViewById(R.id.etName);
        btnGreet   = findViewById(R.id.btnGreet);
        btnClear   = findViewById(R.id.btnClear);
        tvMessage  = findViewById(R.id.tvMessage);
        tvCounter  = findViewById(R.id.tvCounter);

        // Set click listener on the Greet button
        btnGreet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleGreet();
            }
        });

        // Set click listener on the Clear button
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleClear();
            }
        });
    }

    // Handle greet button click
    private void handleGreet() {
        String name = etName.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "⚠ Please enter your name!", Toast.LENGTH_SHORT).show();
            tvMessage.setText("");
        } else {
            clickCount++;
            String greeting = "👋 Hello, " + name + "!\nWelcome to Android Development! 🚀";
            tvMessage.setText(greeting);
            tvCounter.setText("Greetings sent: " + clickCount);
            Toast.makeText(this, "Greeting sent to " + name + "!", Toast.LENGTH_SHORT).show();
        }
    }

    // Handle clear button click
    private void handleClear() {
        etName.setText("");
        tvMessage.setText("");
        tvCounter.setText("Greetings sent: 0");
        clickCount = 0;
        Toast.makeText(this, "Cleared!", Toast.LENGTH_SHORT).show();
    }
}
