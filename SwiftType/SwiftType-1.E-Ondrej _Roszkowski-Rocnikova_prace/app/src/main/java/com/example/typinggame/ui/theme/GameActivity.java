package com.example.typinggame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.ComponentActivity;


public class GameActivity extends ComponentActivity {

    private boolean keyboardVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        //getSharedPreferences("progress", MODE_PRIVATE).edit().putInt("unlocked", 10).apply();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        SharedPreferences prefs = getSharedPreferences("progress", MODE_PRIVATE);
        int unlockedLesson = prefs.getInt("unlocked", 1);

        Button btnToggleKeyboard = findViewById(R.id.btnToggleKeyboard);
        View keyboardOverlay = findViewById(R.id.keyboardOverlay);

        Button[] buttons = {
                findViewById(R.id.btnLesson1),
                findViewById(R.id.btnLesson2),
                findViewById(R.id.btnLesson3),
                findViewById(R.id.btnLesson4),
                findViewById(R.id.btnLesson5),
                findViewById(R.id.btnLesson6),
                findViewById(R.id.btnLesson7),
                findViewById(R.id.btnLesson8),
                findViewById(R.id.btnLesson9),
                findViewById(R.id.btnPractice)
        };

        // lock lessons
        for (int i = 0; i < buttons.length; i++) {
            if (i + 1 > unlockedLesson) {
                buttons[i].setEnabled(false);
                buttons[i].setAlpha(0.4f);
            }
        }

        // lesson click
        for (int i = 0; i < buttons.length; i++) {
            int lessonNumber = i + 1;
            buttons[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (lessonNumber == 1) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.Lesson1Activity.class));
                    } else if (lessonNumber == 2) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.Lesson2Activity.class));
                    } else if (lessonNumber == 3) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.Lesson3Activity.class));
                    } else if (lessonNumber == 4) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.Lesson4Activity.class));
                    } else if (lessonNumber == 5) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.Lesson5Activity.class));
                    } else if (lessonNumber == 6) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.Lesson6Activity.class));
                    } else if (lessonNumber == 7) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.Lesson7Activity.class));
                    } else if (lessonNumber == 8) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.Lesson8Activity.class));
                    } else if (lessonNumber == 9) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.Lesson9Activity.class));
                    } else if (lessonNumber == 10) {
                        startActivity(new Intent(GameActivity.this, com.example.typinggame.PracticeActivity.class));
                    }
                }
            });
        }


        // show / hide keyboard
        btnToggleKeyboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                keyboardVisible = !keyboardVisible;
                if (keyboardVisible) {
                    keyboardOverlay.setVisibility(View.VISIBLE);
                    btnToggleKeyboard.setText("HIDE KEYBOARD");
                } else {
                    keyboardOverlay.setVisibility(View.GONE);
                    btnToggleKeyboard.setText("SHOW KEYBOARD");
                }
            }
        });

        // ... existing btnBack click listener

        findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }  // end of onCreate

    @Override
    protected void onResume() {
        super.onResume();

        SharedPreferences prefs = getSharedPreferences("progress", MODE_PRIVATE);
        int unlockedLesson = prefs.getInt("unlocked", 1);

        Button[] buttons = {
                findViewById(R.id.btnLesson1),
                findViewById(R.id.btnLesson2),
                findViewById(R.id.btnLesson3),
                findViewById(R.id.btnLesson4),
                findViewById(R.id.btnLesson5),
                findViewById(R.id.btnLesson6),
                findViewById(R.id.btnLesson7),
                findViewById(R.id.btnLesson8),
                findViewById(R.id.btnLesson9),
                findViewById(R.id.btnPractice)
        };

        for (int i = 0; i < buttons.length; i++) {
            if (i + 1 <= unlockedLesson) {
                buttons[i].setEnabled(true);
                buttons[i].setAlpha(1f);
            } else {
                buttons[i].setEnabled(false);
                buttons[i].setAlpha(0.4f);
            }
        }
    }
}