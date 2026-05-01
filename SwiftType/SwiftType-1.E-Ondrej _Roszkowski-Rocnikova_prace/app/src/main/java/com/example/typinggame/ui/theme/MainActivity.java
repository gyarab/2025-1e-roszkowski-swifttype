package com.example.typinggame;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;

import androidx.activity.ComponentActivity;

public class MainActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // napojeni vzhledu z xml

        Button btnPlay = findViewById(R.id.btnPlay);
        Button btnQuit = findViewById(R.id.btnQuit);

        addPressAnimation(btnPlay);
        addPressAnimation(btnQuit);

        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, com.example.typinggame.GameActivity.class)); // spusteni nove obrazovky
            }
        });

        btnQuit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // zavreni obrazovky
            }
        });
    }

    private void addPressAnimation(Button button) {
        button.setOnTouchListener(new View.OnTouchListener() { // sledovani fyzickeho dotyku prstu
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN: // moment polozeni prstu
                        v.animate().scaleX(0.85f).scaleY(0.85f).alpha(0.6f).setDuration(100).start(); // zmenseni a zprhledneni pro efekt zmacknuti
                        break;
                    case MotionEvent.ACTION_UP: // zvednuti prstu
                    case MotionEvent.ACTION_CANCEL: // vyjeti prstem mimo tlacitko
                        v.animate().scaleX(1f).scaleY(1f).alpha(1f).setDuration(100).start(); // navrat do puvodni podoby
                        break;
                }
                return false; // poslani eventu dal aby fungoval i bezny klik
            }
        });
    }
}