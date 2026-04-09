package com.keerthana.quizapp;

import java.util.List;

public class Question {
    private String questionText;
    private String[] options;
    private List<Integer> correctIndexes; // supports multiple correct answers
    private boolean isMultipleChoice;     // true = checkboxes, false = radio

    public Question(String questionText, String[] options,
                    List<Integer> correctIndexes, boolean isMultipleChoice) {
        this.questionText = questionText;
        this.options = options;
        this.correctIndexes = correctIndexes;
        this.isMultipleChoice = isMultipleChoice;
    }

    public String getQuestionText() { return questionText; }
    public String[] getOptions() { return options; }
    public List<Integer> getCorrectIndexes() { return correctIndexes; }
    public boolean isMultipleChoice() { return isMultipleChoice; }
}