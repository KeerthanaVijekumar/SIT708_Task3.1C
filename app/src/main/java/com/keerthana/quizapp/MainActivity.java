package com.keerthana.quizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Apply saved theme BEFORE setContentView
        SharedPreferences prefs = getSharedPreferences("QuizPrefs", MODE_PRIVATE);
        boolean isDark = prefs.getBoolean("darkMode", false);
        setTheme(isDark ? R.style.Theme_QuizApp_Dark : R.style.Theme_QuizApp_Light);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        btnStart = findViewById(R.id.btnStart);

        // Restore name if returning from results
        String savedName = prefs.getString("userName", "");
        etName.setText(savedName);

        btnStart.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }
            // Save name
            prefs.edit().putString("userName", name).apply();

            Intent intent = new Intent(this, QuizActivity.class);
            intent.putExtra("userName", name);
            startActivity(intent);
        });
    }
}