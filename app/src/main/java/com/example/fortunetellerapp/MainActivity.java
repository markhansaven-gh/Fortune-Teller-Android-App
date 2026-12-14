package com.example.fortunetellerapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

public class MainActivity extends ReadingActivity {
    static final String EXTRA_QUESTION = "QUESTION";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setReadingContent(R.layout.activity_main);

        EditText questionInput = findViewById(R.id.question_input);
        findViewById(R.id.tell_fortune_button).setOnClickListener(view -> {
            String question = questionInput.getText().toString().trim();
            if (question.isEmpty()) {
                return;
            }

            Intent reading = new Intent(this, ResultActivity.class);
            reading.putExtra(EXTRA_QUESTION, question);
            startActivity(reading);
        });
    }
}
