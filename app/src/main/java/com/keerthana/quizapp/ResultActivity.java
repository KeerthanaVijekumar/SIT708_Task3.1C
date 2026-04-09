package com.keerthana.quizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SharedPreferences prefs = getSharedPreferences("QuizPrefs", MODE_PRIVATE);
        boolean isDark = prefs.getBoolean("darkMode", false);
        setTheme(isDark ? R.style.Theme_QuizApp_Dark : R.style.Theme_QuizApp_Light);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        int score   = getIntent().getIntExtra("score", 0);
        int total   = getIntent().getIntExtra("total", 5);
        String name = getIntent().getStringExtra("userName");

        TextView tvCongrats = findViewById(R.id.tvCongrats);
        TextView tvScore    = findViewById(R.id.tvScore);
        Button btnNewQuiz   = findViewById(R.id.btnTakeNewQuiz);
        Button btnFinish    = findViewById(R.id.btnFinish);

        tvCongrats.setText("Congratulations, " + name + "!");
        tvScore.setText("Your Score: " + score + "/" + total);

        btnNewQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            // Flags clear the back stack so pressing back doesn't return to quiz
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        btnFinish.setOnClickListener(v -> finishAffinity()); // closes entire app
    }
}