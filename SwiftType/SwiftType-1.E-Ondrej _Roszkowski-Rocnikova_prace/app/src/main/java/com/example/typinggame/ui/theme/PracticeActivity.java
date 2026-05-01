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

public class PracticeActivity extends ComponentActivity {

    private final List<String> allSentences = Arrays.asList(
            "The philosopher contemplates the paradox profoundly.",
            "A physicist hypothesizes the phenomenon rigorously.",
            "The historian elucidates the event meticulously.",
            "A biologist scrutinizes the ecosystem thoroughly.",
            "The poet weaves the sonnet eloquently.",
            "An architect conceptualizes the structure innovatively.",
            "The entrepreneur orchestrates the venture tenaciously.",
            "A detective deconstructs the enigma astutely.",
            "The psychologist analyzes the psyche introspectively.",
            "An astronomer extrapolates the constellation precisely.",
            "The philosopher debates the ethics fervently.",
            "A physicist quantifies the equation accurately.",
            "The historian reconstructs the narrative vividly.",
            "A biologist synthesizes the organism complexly.",
            "The poet evokes the emotion sublimely.",
            "An architect fabricates the blueprint masterfully.",
            "The entrepreneur navigates the market shrewdly.",
            "A detective unravels the conspiracy methodically.",
            "The psychologist probes the subconscious deeply.",
            "An astronomer charts the galaxy comprehensively.",
            "The philosopher ponders the existence metaphysically.",
            "A physicist simulates the reaction computationally.",
            "The historian annotates the manuscript scholarly.",
            "A biologist dissects the specimen minutely.",
            "The poet alludes the metaphor cryptically.",
            "An architect envisions the edifice grandiosely.",
            "The entrepreneur strategizes the merger astutely.",
            "A detective corroborates the alibi meticulously.",
            "The psychologist interprets the dream symbolically.",
            "An astronomer speculates the nebula theoretically.",
            "The philosopher critiques the ideology incisively.",
            "A physicist formulates the theorem elegantly.",
            "The historian chronicles the dynasty exhaustively.",
            "A biologist classifies the species taxonomically.",
            "The poet personifies the abstract lyrically.",
            "An architect integrates the sustainable design seamlessly.",
            "The entrepreneur monetizes the innovation profitably.",
            "A detective infiltrates the syndicate covertly.",
            "The psychologist evaluates the cognitive bias objectively.",
            "An astronomer calibrates the telescope precisely.",
            "The philosopher synthesizes the doctrines holistically.",
            "A physicist verifies the hypothesis experimentally.",
            "The historian contextualizes the artifact historically.",
            "A biologist engineers the genome precisely.",
            "The poet distills the essence poetically.",
            "An architect optimizes the spatial flow functionally.",
            "The entrepreneur pioneers the industry disruptively.",
            "A detective deciphers the cipher ingeniously.",
            "The psychologist mitigates the trauma therapeutically.",
            "An astronomer predicts the eclipse accurately.",
            "The philosopher reconciles the contradictions dialectically.",
            "A physicist quantizes the particle theoretically.",
            "The historian transcribes the ancient text faithfully.",
            "A biologist cultivates the culture aseptically.",
            "The poet invokes the muse inspirationally.",
            "An architect harmonizes the aesthetics structurally.",
            "The entrepreneur capitalizes the opportunity opportunistically.",
            "A detective substantiates the theory empirically.",
            "The psychologist elucidates the behavior psychologically.",
            "An astronomer maps the singularity hypothetically.",
            "The philosopher interrogates the assumption skeptically.",
            "A physicist models the singularity mathematically.",
            "The historian authenticates the relic archaeologically.",
            "A biologist sequences the genome meticulously.",
            "The poet transfigures the mundane transcendentally.",
            "An architect conceptualizes the utopia visionarily.",
            "The entrepreneur catalyzes the paradigm shift radically.",
            "A detective extrapolates the motive psychologically.",
            "The psychologist deconstructs the defense mechanism analytically.",
            "An astronomer hypothesizes the multiverse cosmologically.",
            "The philosopher synthesizes the ontology existentially.",
            "A physicist corroborates the relativity empirically.",
            "The historian reconstructs the causality chronologically.",
            "A biologist manipulates the phenotype genetically.",
            "The poet encapsulates the zeitgeist concisely.",
            "An architect orchestrates the urban symphony symbiotically.",
            "The entrepreneur forges the alliance synergistically.",
            "A detective decodes the subterfuge cryptographically.",
            "The psychologist navigates the transference dynamically.",
            "An astronomer quantifies the dark matter observationally.",
            "The philosopher deconstructs the hegemony critically.",
            "A physicist extrapolates the quantum entanglement probabilistically.",
            "The historian contextualizes the upheaval socioeconomically.",
            "A biologist engineers the symbiosis ecologically.",
            "The poet allegorizes the human condition universally.",
            "An architect engineers the resilience sustainably.",
            "The entrepreneur disrupts the equilibrium innovatively.",
            "A detective reconstructs the sequence forensically.",
            "The psychologist integrates the archetypes therapeutically.",
            "An astronomer speculates the exoplanet habitability astrobiologically.",
            "The philosopher reconciles the dualism monistically.",
            "A physicist validates the string theory theoretically.",
            "The historian annotates the palimpsest paleographically.",
            "A biologist curates the biodiversity conservatively.",
            "The poet distills the epiphany epigrammatically.",
            "An architect reimagines the metropolis futuristically.",
            "The entrepreneur architects the ecosystem entrepreneurially.",
            "A detective unravels the palimpsest hermeneutically.",
            "The psychologist unveils the shadow unconsciously.",
            "An astronomer contemplates the singularity eschatologically."
    );

    private List<String> sentences = new ArrayList<>();
    private TextView sentenceView;
    private TextView wordsLeftDisplay;

    private int currentSentenceIndex = 0;
    private int currentWordIndex = 0;
    private String[] currentWords;
    private int sentencesLeft = 8;

    private boolean isFlashing = false;
    private boolean gameOver = false;
    private int livesLeft = 3;

    private static final long TIMER_MS = 120000;

    private ValueAnimator timerAnimator;
    private int fullWidth = 0;
    private View timerFill;
    private EditText editInput;
    private ImageView[] hearts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_practice);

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
        sentences = new ArrayList<>(temp.subList(0, 8));

        sentencesLeft = 8;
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

                if (currentSentenceIndex >= 8) {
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
        // chybi ukladani do sharedpreferences protoze z treninku se zadna dalsi lekce neodemyka
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_completed);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

        ((TextView) dialog.findViewById(R.id.txtCompleted)).setText("Good job!"); // misto nazvu pochvala

        TextView btnContinue = dialog.findViewById(R.id.btnContinue);
        btnContinue.setText("PRACTICE AGAIN");
        btnContinue.setOnClickListener(v -> {
            dialog.dismiss();
            finish();
            startActivity(getIntent()); // trenink se po kliknuti rovnou restartuje od zacatku
        });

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