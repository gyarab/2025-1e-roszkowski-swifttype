package com.example.typinggame;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Lesson6Activity extends ComponentActivity {

    private final List<String> allSentences = Arrays.asList(
            "My friend builds a story because it is difficult.",
            "A driver creates a new idea because it improves things.",
            "An artist explains a new idea because it works well.",
            "The writer discovers a result because it improves things.",
            "The student improves a new idea because it saves time.",
            "An artist explains a project because it helps people.",
            "A singer designs a problem because it improves things.",
            "My friend builds a result because it matters.",
            "A driver develops a design because it improves things.",
            "The player explains a model because it is important.",
            "An artist explains a plan because it solves a problem.",
            "An engineer prepares a plan because it works well.",
            "A singer changes a plan because it helps people.",
            "An artist builds a new idea because it solves a problem.",
            "A driver creates a project because it is needed.",
            "The player fixes a result because it saves time.",
            "The player prepares a system because it works well.",
            "The writer develops a story because it is useful.",
            "An engineer fixes a solution because it solves a problem.",
            "The student explains a problem because it solves a problem.",
            "A teacher prepares a problem because it works well.",
            "The writer fixes a system because it helps people.",
            "A teacher improves a result because it is useful.",
            "The writer creates a result because it saves time.",
            "The student explains a project because it is useful.",
            "An artist designs a problem because it is needed.",
            "The player prepares a problem because it is useful.",
            "My friend prepares a result because it works well.",
            "An engineer discovers a problem because it saves time.",
            "A teacher improves a plan because it is useful.",
            "A singer builds a design because it is difficult.",
            "A driver discovers a project because it is useful.",
            "A teacher designs a design because it helps people.",
            "My friend creates a story because it is useful.",
            "An artist explains a project because it is important.",
            "An artist discovers a solution because it improves things.",
            "The student builds a solution because it matters.",
            "The player improves a solution because it is needed.",
            "The writer creates a system because it is difficult.",
            "The player fixes a design because it saves time.",
            "My friend develops a problem because it solves a problem.",
            "The writer builds a new idea because it is needed.",
            "My friend builds a design because it helps people.",
            "An artist discovers a story because it improves things.",
            "A teacher fixes a result because it is useful.",
            "The player develops a result because it works well.",
            "The traveler creates a new idea because it saves time.",
            "My friend fixes a project because it improves things.",
            "A teacher changes a model because it works well.",
            "An artist discovers a result because it improves things.",
            "An artist discovers a plan because it helps people.",
            "A singer explains a solution because it works well.",
            "A singer explains a result because it is needed.",
            "A driver discovers a new idea because it is useful.",
            "The writer discovers a project because it solves a problem.",
            "A teacher fixes a problem because it helps people.",
            "A teacher discovers a model because it saves time.",
            "The player prepares a design because it is useful.",
            "An engineer discovers a story because it saves time.",
            "A singer discovers a design because it is useful.",
            "A singer designs a solution because it is important.",
            "The player discovers a design because it is needed.",
            "The writer improves a story because it is useful.",
            "The player builds a system because it improves things.",
            "An artist designs a model because it is needed.",
            "A singer builds a problem because it is needed.",
            "A singer develops a system because it solves a problem.",
            "The writer changes a new idea because it solves a problem.",
            "A teacher develops a project because it works well.",
            "An artist improves a model because it helps people.",
            "The traveler builds a project because it matters.",
            "A teacher changes a new idea because it solves a problem.",
            "A teacher fixes a solution because it works well.",
            "The student changes a new idea because it is useful.",
            "A teacher explains a problem because it is needed.",
            "The writer develops a result because it improves things.",
            "A singer changes a problem because it is needed.",
            "An artist creates a problem because it is difficult.",
            "The writer changes a system because it improves things.",
            "A driver improves a design because it helps people.",
            "An artist builds a story because it helps people.",
            "A teacher fixes a project because it is important.",
            "An engineer fixes a problem because it is important.",
            "The student creates a problem because it solves a problem.",
            "The player fixes a problem because it is needed.",
            "A driver prepares a project because it is useful.",
            "A driver develops a solution because it is needed.",
            "A singer creates a new idea because it works well.",
            "The writer develops a result because it matters.",
            "The student builds a new idea because it is useful.",
            "An artist builds a plan because it helps people.",
            "The student improves a plan because it improves things.",
            "An engineer changes a new idea because it is important.",
            "A singer designs a plan because it matters.",
            "An artist explains a result because it is important.",
            "My friend prepares a project because it improves things.",
            "The player discovers a project because it saves time.",
            "An engineer improves a system because it helps people.",
            "The writer fixes a new idea because it solves a problem.",
            "The traveler discovers a design because it helps people."
    );

    private List<String> sentences = new ArrayList<>();
    private TextView sentenceView;
    private TextView wordsLeftDisplay;

    private int currentSentenceIndex = 0;
    private int currentWordIndex = 0;
    private String[] currentWords;
    private int sentencesLeft = 5;

    private boolean isFlashing = false;
    private boolean gameOver = false;
    private int livesLeft = 3;

    private static final long TIMER_MS = 100000;

    private ValueAnimator timerAnimator;
    private int fullWidth = 0;
    private View timerFill;
    private EditText editInput;
    private ImageView[] hearts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson6);

        editInput        = findViewById(R.id.editInput);
        timerFill        = findViewById(R.id.timerFill);
        sentenceView     = findViewById(R.id.sentence1);
        wordsLeftDisplay = findViewById(R.id.wordsLeftDisplay);

        hearts = new ImageView[]{
                findViewById(R.id.heart1),
                findViewById(R.id.heart2),
                findViewById(R.id.heart3)
        };

        List<String> temp = new ArrayList<>(allSentences);
        Collections.shuffle(temp);
        sentences = new ArrayList<>(temp.subList(0, 5));

        sentencesLeft = 5;
        loadCurrentSentence();
        wordsLeftDisplay.setText("Left: " + sentencesLeft);

        editInput.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);

        timerFill.post(() -> {
            fullWidth = timerFill.getWidth();
            startTimer();
        });

        editInput.setOnEditorActionListener((v, actionId, event) -> {
            if (isFlashing || gameOver) return true;
            if (actionId == EditorInfo.IME_ACTION_NEXT || actionId == EditorInfo.IME_ACTION_DONE) {
                checkSubmittedWord(editInput.getText().toString().trim());
                return true;
            }
            return false;
        });

        editInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isFlashing || gameOver) return;
                String typed = s.toString();
                if (typed.isEmpty()) return;

                String targetWord = currentWords[currentWordIndex];
                boolean isLastWord = (currentWordIndex == currentWords.length - 1);

                if (!isLastWord) {
                    if (typed.endsWith(" ") || typed.endsWith("\n")) {
                        checkSubmittedWord(typed.trim());
                        return;
                    }
                } else {
                    if (typed.equals(targetWord)) {
                        checkSubmittedWord(typed.trim());
                        return;
                    }
                }

                if (!targetWord.startsWith(typed)) {
                    triggerMistake();
                }
            }
        });
    }

    private void loadCurrentSentence() {
        currentWords = sentences.get(currentSentenceIndex).split(" ");
        currentWordIndex = 0;
        highlightSentence();
    }

    private void highlightSentence() {
        SpannableStringBuilder ssb = new SpannableStringBuilder();
        for (int w = 0; w < currentWords.length; w++) {
            int start = ssb.length();
            ssb.append(currentWords[w]);
            int end = ssb.length();

            if (w < currentWordIndex) {
                ssb.setSpan(new StyleSpan(android.graphics.Typeface.BOLD), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                ssb.setSpan(new ForegroundColorSpan(0xFF000000), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            } else if (w == currentWordIndex) {
                ssb.setSpan(new ForegroundColorSpan(0xFF000000), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            } else {
                ssb.setSpan(new ForegroundColorSpan(0xFFBBBBBB), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }

            if (w < currentWords.length - 1) ssb.append(" ");
        }
        sentenceView.setText(ssb);
    }

    private void checkSubmittedWord(String typed) {
        String targetWord = currentWords[currentWordIndex];

        if (typed.equals(targetWord)) {
            currentWordIndex++;
            isFlashing = true;
            editInput.setBackgroundResource(R.drawable.btn_correct);

            if (currentWordIndex >= currentWords.length) {
                sentencesLeft--;
                wordsLeftDisplay.setText("Left: " + sentencesLeft);
                currentSentenceIndex++;

                if (currentSentenceIndex >= 5) {
                    gameOver = true;
                    if (timerAnimator != null) timerAnimator.cancel();
                    new Handler(Looper.getMainLooper()).postDelayed(this::showCompletedDialog, 500);
                    return;
                } else {
                    loadCurrentSentence();
                }
            } else {
                highlightSentence();
            }

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                editInput.setText("");
                editInput.setBackgroundResource(R.drawable.btn_keyboard);
                isFlashing = false;
            }, 80);
        } else {
            triggerMistake();
        }
    }

    private void triggerMistake() {
        isFlashing = true;
        livesLeft--;
        updateHearts();
        editInput.setBackgroundResource(R.drawable.btn_wrong);

        if (livesLeft <= 0) {
            gameOver = true;
            if (timerAnimator != null) timerAnimator.cancel();
            new Handler(Looper.getMainLooper()).postDelayed(this::showMistakesDialog, 500);
            return;
        }

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            editInput.setText("");
            editInput.setBackgroundResource(R.drawable.btn_keyboard);
            isFlashing = false;
        }, 400);
    }

    private void updateHearts() {
        for (int i = 0; i < hearts.length; i++) {
            hearts[i].setImageResource(i < livesLeft ? R.drawable.heart_full : R.drawable.heart_empty);
        }
    }

    private void startTimer() {
        timerAnimator = ValueAnimator.ofInt(fullWidth, 0);
        timerAnimator.setDuration(TIMER_MS);
        timerAnimator.setInterpolator(new LinearInterpolator());
        timerAnimator.addUpdateListener(animation -> {
            int val = (int) animation.getAnimatedValue();
            ViewGroup.LayoutParams params = timerFill.getLayoutParams();
            params.width = val;
            timerFill.setLayoutParams(params);
        });
        timerAnimator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                if (!isFinishing() && !gameOver && (int) timerAnimator.getAnimatedValue() == 0) {
                    gameOver = true;
                    showTimesUpDialog();
                }
            }
        });
        timerAnimator.start();
    }

    private void showCompletedDialog() {
        getSharedPreferences("progress", MODE_PRIVATE).edit().putInt("unlocked", 7).apply();
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_completed);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        ((TextView) dialog.findViewById(R.id.txtCompleted)).setText("Lesson 6");
        dialog.findViewById(R.id.btnContinue).setOnClickListener(v -> { dialog.dismiss(); finish(); });
        dialog.show();
    }

    private void showTimesUpDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_timesup);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.findViewById(R.id.btnTryAgain).setOnClickListener(v -> { dialog.dismiss(); finish(); startActivity(getIntent()); });
        dialog.findViewById(R.id.btnBackToMenu).setOnClickListener(v -> { dialog.dismiss(); finish(); });
        dialog.show();
    }

    private void showMistakesDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_mistakes);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.findViewById(R.id.btnTryAgain).setOnClickListener(v -> { dialog.dismiss(); finish(); startActivity(getIntent()); });
        dialog.findViewById(R.id.btnBackToMenu).setOnClickListener(v -> { dialog.dismiss(); finish(); });
        dialog.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timerAnimator != null) timerAnimator.cancel();
    }
}