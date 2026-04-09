package com.keerthana.quizapp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuestionBank {
    public static List<Question> getQuestions() {
        List<Question> list = new ArrayList<>();

        // Single correct answer questions (isMultipleChoice = false)
        list.add(new Question(
                "What is the capital of Australia?",
                new String[]{"Sydney", "Melbourne", "Canberra", "Brisbane"},
                Arrays.asList(2),
                false));

        list.add(new Question(
                "Which planet is closest to the Sun?",
                new String[]{"Venus", "Mercury", "Earth", "Mars"},
                Arrays.asList(1),
                false));

        list.add(new Question(
                "What is 12 x 12?",
                new String[]{"132", "144", "154", "124"},
                Arrays.asList(1),
                false));

        // Multiple correct answer questions (isMultipleChoice = true)
        list.add(new Question(
                "Which of these are programming languages? (Select all that apply)",
                new String[]{"Java", "HTML", "Python", "Photoshop"},
                Arrays.asList(0, 2),
                true));

        list.add(new Question(
                "Which of these are planets in our Solar System? (Select all that apply)",
                new String[]{"Mars", "Pluto", "Jupiter", "Sun"},
                Arrays.asList(0, 2),
                true));

        list.add(new Question(
                "Which of these are primary colors? (Select all that apply)",
                new String[]{"Red", "Green", "Blue", "Purple"},
                Arrays.asList(0, 2),
                true));

        list.add(new Question(
                "What does HTTP stand for?",
                new String[]{"HyperText Transfer Protocol",
                        "High Text Transfer Process",
                        "HyperText Transmission Path",
                        "Hybrid Transfer Text Protocol"},
                Arrays.asList(0),
                false));

        return list;
    }
}