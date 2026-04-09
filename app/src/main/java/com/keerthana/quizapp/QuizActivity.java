package com.keerthana.quizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    TextView tvQuestion, tvProgress, tvHint;
    RadioGroup radioGroup;
    LinearLayout checkBoxGroup;
    RadioButton[] radioButtons = new RadioButton[4];
    CheckBox[] checkBoxes = new CheckBox[4];
    Button btnSubmit;
    ProgressBar progressBar;
    SwitchCompat switchDarkMode;

    List<Question> questions;
    int currentIndex = 0;
    int score = 0;
    boolean answered = false;
    String userName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SharedPreferences prefs = getSharedPreferences("QuizPrefs", MODE_PRIVATE);
        boolean isDark = prefs.getBoolean("darkMode", false);
        setTheme(isDark ? R.style.Theme_QuizApp_Dark : R.style.Theme_QuizApp_Light);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        userName = getIntent().getStringExtra("userName");
        questions = QuestionBank.getQuestions();
        currentIndex = prefs.getInt("currentIndex", 0);
        score = prefs.getInt("score", 0);

        tvQuestion    = findViewById(R.id.tvQuestion);
        tvProgress    = findViewById(R.id.tvProgress);
        tvHint        = findViewById(R.id.tvHint);
        progressBar   = findViewById(R.id.progressBar);
        btnSubmit     = findViewById(R.id.btnSubmit);
        switchDarkMode = findViewById(R.id.switchDarkMode);
        radioGroup    = findViewById(R.id.radioGroup);
        checkBoxGroup = findViewById(R.id.checkBoxGroup);

        radioButtons[0] = findViewById(R.id.rbOption0);
        radioButtons[1] = findViewById(R.id.rbOption1);
        radioButtons[2] = findViewById(R.id.rbOption2);
        radioButtons[3] = findViewById(R.id.rbOption3);

        checkBoxes[0] = findViewById(R.id.cbOption0);
        checkBoxes[1] = findViewById(R.id.cbOption1);
        checkBoxes[2] = findViewById(R.id.cbOption2);
        checkBoxes[3] = findViewById(R.id.cbOption3);

        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchDarkMode.setOnCheckedChangeListener(null);
        switchDarkMode.setChecked(isDark);
        switchDarkMode.setOnCheckedChangeListener((btn, isChecked) -> {
            getSharedPreferences("QuizPrefs", MODE_PRIVATE)
                    .edit()
                    .putBoolean("darkMode", isChecked)
                    .putInt("currentIndex", currentIndex)
                    .putInt("score", score)
                    .commit();
            recreate();
        });

        btnSubmit.setOnClickListener(v -> {
            if (!answered) {
                handleSubmit(prefs);
            } else {
                // NEXT
                currentIndex++;
                if (currentIndex < questions.size()) {
                    loadQuestion();
                } else {
                    // Clear saved progress before going to results
                    prefs.edit()
                            .putInt("currentIndex", 0)
                            .putInt("score", 0)
                            .commit();
                    Intent intent = new Intent(this, ResultActivity.class);
                    intent.putExtra("score", score);
                    intent.putExtra("total", questions.size());
                    intent.putExtra("userName", userName);
                    startActivity(intent);
                    finish();
                }
            }
        });

        loadQuestion();
    }

    void handleSubmit(SharedPreferences prefs) {
        Question q = questions.get(currentIndex);
        List<Integer> correct = q.getCorrectIndexes();

        if (q.isMultipleChoice()) {
            // Get selected checkboxes
            List<Integer> selected = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                if (checkBoxes[i].isChecked()) selected.add(i);
            }
            if (selected.isEmpty()) return; // nothing selected

            answered = true;

            // Disable all checkboxes
            for (CheckBox cb : checkBoxes) cb.setEnabled(false);

            // Color feedback
            for (int i = 0; i < 4; i++) {
                if (correct.contains(i)) {
                    checkBoxes[i].setBackgroundColor(Color.GREEN);
                } else if (selected.contains(i)) {
                    checkBoxes[i].setBackgroundColor(Color.RED);
                }
            }

            // Score: only full correct selection gets a point
            if (selected.equals(correct)) score++;

        } else {
            // Single answer via RadioGroup
            int selectedId = radioGroup.getCheckedRadioButtonId();
            if (selectedId == -1) return; // nothing selected

            answered = true;
            int selectedIndex = -1;
            for (int i = 0; i < 4; i++) {
                if (radioButtons[i].getId() == selectedId) {
                    selectedIndex = i;
                }
                radioButtons[i].setEnabled(false);
            }

            // Color feedback
            radioButtons[correct.get(0)].setBackgroundColor(Color.GREEN);
            if (selectedIndex != correct.get(0)) {
                radioButtons[selectedIndex].setBackgroundColor(Color.RED);
            } else {
                score++;
            }
        }

        btnSubmit.setText("NEXT");
    }

    void loadQuestion() {
        answered = false;
        btnSubmit.setText("SUBMIT");

        Question q = questions.get(currentIndex);
        tvQuestion.setText(q.getQuestionText());

        String[] opts = q.getOptions();

        if (q.isMultipleChoice()) {
            // Show checkboxes, hide radio buttons
            radioGroup.setVisibility(View.GONE);
            checkBoxGroup.setVisibility(View.VISIBLE);
            tvHint.setText("(Select all that apply)");

            for (int i = 0; i < 4; i++) {
                checkBoxes[i].setText(opts[i]);
                checkBoxes[i].setChecked(false);
                checkBoxes[i].setEnabled(true);
                checkBoxes[i].setBackgroundColor(Color.parseColor("#F5F5F5"));
            }

        } else {
            // Show radio buttons, hide checkboxes
            radioGroup.setVisibility(View.VISIBLE);
            checkBoxGroup.setVisibility(View.GONE);
            tvHint.setText("(Select one answer)");

            radioGroup.clearCheck();
            for (int i = 0; i < 4; i++) {
                radioButtons[i].setText(opts[i]);
                radioButtons[i].setEnabled(true);
                radioButtons[i].setBackgroundColor(Color.parseColor("#F5F5F5"));
            }
        }

        // Update progress
        int progress = (int) ((currentIndex / (float) questions.size()) * 100);
        progressBar.setProgress(progress);
        tvProgress.setText("Question " + (currentIndex + 1) + " of " + questions.size());
    }
}