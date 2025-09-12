package com.example.chemmystery;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class QuestionActivity_1 extends AppCompatActivity {

    TextView preaw1, preaw2, preaw3, preaw4;

    private final String correctAnswer = "B";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.p_2);

        preaw1 = findViewById(R.id.preaw_1);
        preaw2 = findViewById(R.id.preaw_2);
        preaw3 = findViewById(R.id.preaw_3);
        preaw4 = findViewById(R.id.preaw_4);


        preaw1.setOnClickListener(v -> checkAnswer("A"));
        preaw2.setOnClickListener(v -> checkAnswer("B"));
        preaw3.setOnClickListener(v -> checkAnswer("C"));
        preaw4.setOnClickListener(v -> checkAnswer("D"));
    }

    private void checkAnswer(String selected) {
        boolean isCorrect = selected.equalsIgnoreCase(correctAnswer);
        String title = isCorrect ? "ถูกต้อง 🎉" : "ผิด ❌";
        String message = isCorrect
                ? "คุณตอบ " + selected + " ถูกต้อง!"
                : "คุณตอบ " + selected + " ผิด\nคำตอบที่ถูกคือ " + correctAnswer;

        showResultDialog(title, message);
    }

    private void showResultDialog(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("ตกลง", (dialog, which) -> dialog.dismiss())
                .show();
    }
}