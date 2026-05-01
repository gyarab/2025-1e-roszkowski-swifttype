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

public class Lesson3Activity extends ComponentActivity {

    private final List<String> allSentences = Arrays.asList(
            "The child kicks the ball happily.",
            "The dog chases the cat quickly.",
            "A teacher reads the story carefully.",
            "The bird sings the song loudly.",
            "A student writes the letter excitedly.",
            "The mother bakes the cake gently.",
            "The father drives the car safely.",
            "A friend helps the team kindly.",
            "The cat catches the mouse silently.",
            "A player throws the ball strongly.",
            "The boy draws the picture beautifully.",
            "The girl jumps the rope fast.",
            "A doctor checks the patient calmly.",
            "The chef cooks the meal perfectly.",
            "The baby smiles the toy sweetly.",
            "A worker builds the house strongly.",
            "The teacher explains the lesson clearly.",
            "The student solves the puzzle easily.",
            "A bird flies the sky gracefully.",
            "The dog barks the warning loudly.",
            "The child eats the apple quickly.",
            "A mother hugs the baby warmly.",
            "The father tells the joke funnily.",
            "A cat watches the bird quietly.",
            "The player wins the game proudly.",
            "The boy reads the book slowly.",
            "The girl paints the flower nicely.",
            "A doctor saves the life bravely.",
            "The chef tastes the soup carefully.",
            "The baby drinks the milk happily.",
            "A worker fixes the machine quickly.",
            "The teacher draws the map clearly.",
            "The student answers the question correctly.",
            "A bird builds the nest carefully.",
            "The dog finds the bone excitedly.",
            "The child opens the gift happily.",
            "A mother washes the clothes gently.",
            "The father repairs the bike skillfully.",
            "A cat climbs the tree quickly.",
            "The player kicks the goal perfectly.",
            "The boy throws the stone far.",
            "The girl sings the melody sweetly.",
            "A doctor helps the sick kindly.",
            "The chef cuts the vegetables sharply.",
            "The baby claps the hands loudly.",
            "A worker carries the box heavily.",
            "The teacher shows the picture nicely.",
            "The student learns the word fast.",
            "A bird catches the worm quickly.",
            "The dog runs the park freely.",
            "The child builds the tower carefully.",
            "A mother reads the bedtime story softly.",
            "The father cooks the dinner well.",
            "A cat licks the milk quietly.",
            "The player scores the point happily.",
            "The boy cleans the room neatly.",
            "The girl waters the flowers gently.",
            "A doctor listens the heart calmly.",
            "The chef serves the plate beautifully.",
            "The baby laughs the joke loudly.",
            "A worker paints the wall evenly.",
            "The teacher asks the question kindly.",
            "The student draws the diagram accurately.",
            "A bird flies the branch gracefully.",
            "The dog digs the hole deeply.",
            "The child finds the toy excitedly.",
            "A mother combs the hair gently.",
            "The father drives the road safely.",
            "A cat hides the toy quietly.",
            "The player passes the ball quickly.",
            "The boy rides the bike fast.",
            "The girl skips the rope happily.",
            "A doctor checks the temperature carefully.",
            "The chef mixes the ingredients smoothly.",
            "The baby crawls the floor slowly.",
            "A worker lifts the box strongly.",
            "The teacher praises the student warmly.",
            "The student writes the essay neatly.",
            "A bird builds the nest warmly.",
            "The dog swims the river bravely.",
            "The child plants the seed carefully.",
            "A mother bakes the cookies sweetly.",
            "The father tells the story excitingly.",
            "A cat chases the ball playfully.",
            "The player wins the match proudly.",
            "The boy solves the riddle cleverly.",
            "The girl draws the picture creatively.",
            "A doctor treats the injury kindly.",
            "The chef prepares the meal perfectly.",
            "The baby holds the toy tightly.",
            "A worker repairs the tool skillfully.",
            "The teacher explains the rule simply.",
            "The student finds the answer quickly.",
            "A bird sings the tune beautifully.",
            "The dog fetches the stick fast.",
            "The child shares the toy kindly.",
            "A mother hugs the child warmly.",
            "The father builds the shelf strongly.",
            "A cat watches the window quietly.",
            "The player throws the ball accurately."
    );

    private List<String> sentences = new ArrayList<>();
    private TextView sentenceView;
    private TextView wordsLeftDisplay;

    private int currentSentenceIndex = 0;
    private int currentWordIndex = 0; // index konkretniho slova v aktualni vete
    private String[] currentWords; // pole do ktereho se rozseka aktualni veta
    private int sentencesLeft = 5;
    private boolean isFlashing = false;
    private boolean gameOver = false;
    private int livesLeft = 5;
    private static final long TIMER_MS = 120000;
    private ValueAnimator timerAnimator;
    private int fullWidth = 0;
    private View timerFill;
    private EditText editInput;
    private ImageView[] hearts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson3);

        editInput        = findViewById(R.id.editInput);
        timerFill        = findViewById(R.id.timerFill);
        sentenceView     = findViewById(R.id.sentence1);
        wordsLeftDisplay = findViewById(R.id.wordsLeftDisplay);

        hearts = new ImageView[]{
                findViewById(R.id.heart1),
                findViewById(R.id.heart2),
                findViewById(R.id.heart3),
                findViewById(R.id.heart4),
                findViewById(R.id.heart5)
        };

        List<String> temp = new ArrayList<>(allSentences);
        Collections.shuffle(temp);
        sentences = new ArrayList<>(temp.subList(0, 5)); // rovnou urizne jen prvnich 5 vet ze zamichaneho seznamu

        sentencesLeft = 5;
        loadCurrentSentence();
        wordsLeftDisplay.setText("Left: " + sentencesLeft);

        editInput.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);

        timerFill.post(() -> {
            fullWidth = timerFill.getWidth();
            startTimer();
        });

        editInput.setOnEditorActionListener((v, actionId, event) -> { // odchyti macknuti enteru na klavesnici
            if (isFlashing || gameOver) return true;
            if (actionId == EditorInfo.IME_ACTION_NEXT || actionId == EditorInfo.IME_ACTION_DONE) { // klavesa pro dalsi nebo hotovo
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
                boolean isLastWord = (currentWordIndex == currentWords.length - 1); // zjisti jestli prave pise posledni slovo ve vete

                if (!isLastWord) {
                    if (typed.endsWith(" ") || typed.endsWith("\n")) { // pokud neni posledni tak se kontroluje po zmacknuti mezery
                        checkSubmittedWord(typed.trim());
                        return;
                    }
                } else {
                    if (typed.equals(targetWord)) { // u posledniho slova neni mezera takze se to potvrdi samo po dopsani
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
        currentWords = sentences.get(currentSentenceIndex).split(" "); // rozseka celou vetu na samostatna slova podle mezer
        currentWordIndex = 0;
        highlightSentence();
    }

    private void highlightSentence() {
        SpannableStringBuilder ssb = new SpannableStringBuilder(); //  formatovani jednotlivych casti textu ruznymi zpusoby
        for (int w = 0; w < currentWords.length; w++) {
            int start = ssb.length(); // ulozi kde slovo zacina
            ssb.append(currentWords[w]);
            int end = ssb.length(); // ulozi kde slovo konci

            if (w < currentWordIndex) {
                ssb.setSpan(new StyleSpan(android.graphics.Typeface.BOLD), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE); // uz napsana slova budou tucna a cerna
                ssb.setSpan(new ForegroundColorSpan(0xFF000000), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            } else if (w == currentWordIndex) {
                ssb.setSpan(new ForegroundColorSpan(0xFF000000), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE); // aktualne psane slovo je cerna
            } else {
                ssb.setSpan(new ForegroundColorSpan(0xFFBBBBBB), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE); // slova co nas cekaji jsou seda
            }

            if (w < currentWords.length - 1) ssb.append(" "); // vrati mezeru zpatky mezi slova
        }
        sentenceView.setText(ssb); // vypsani na displej
    }

    private void checkSubmittedWord(String typed) { // nova metoda na kontrolu slova
        String targetWord = currentWords[currentWordIndex];

        if (typed.equals(targetWord)) {
            currentWordIndex++;
            isFlashing = true;
            editInput.setBackgroundResource(R.drawable.btn_correct);

            if (currentWordIndex >= currentWords.length) { // kontrola jestli uz byla prectena vsechna slova ve vete
                sentencesLeft--;
                wordsLeftDisplay.setText("Left: " + sentencesLeft);
                currentSentenceIndex++;

                if (currentSentenceIndex >= 5) {
                    gameOver = true;
                    if (timerAnimator != null) timerAnimator.cancel();
                    new Handler(Looper.getMainLooper()).postDelayed(this::showCompletedDialog, 500);
                    return;
                } else {
                    loadCurrentSentence(); // nacteni dalsi vety
                }
            } else {
                highlightSentence(); // posunuti obarveni na dalsi slovo
            }

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                editInput.setText("");
                editInput.setBackgroundResource(R.drawable.btn_keyboard);
                isFlashing = false;
            }, 80); // zrychlena animace psani aby slova ve vete odsypala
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
            hearts[i].setImageResource(i < livesLeft ? R.drawable.heart_full : R.drawable.heart_empty); // zkrateny zapis pro prehazovani plneho a prazdneho srdce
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
        getSharedPreferences("progress", MODE_PRIVATE).edit().putInt("unlocked", 4).apply();
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_completed);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        ((TextView) dialog.findViewById(R.id.txtCompleted)).setText("Lesson 3");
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