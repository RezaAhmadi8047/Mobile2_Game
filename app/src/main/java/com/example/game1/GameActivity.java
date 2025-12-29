package com.example.game1;

import android.os.Bundle;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class GameActivity extends AppCompatActivity {

    private LinearLayout wordContainer;
    private GridLayout lettersGrid;
    private List<TextView> wordSlots = new ArrayList<>();

    private LevelManager levelManager;
    private WordRepository repository;
    private GameEngine gameEngine;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        wordContainer = findViewById(R.id.wordContainer);
        lettersGrid = findViewById(R.id.lettersGrid);

        levelManager = new LevelManager(this);
        repository = new WordRepository(this);

        int currentLevel = levelManager.getCurrentLevel();
        WordEntity wordEntity = repository.getWordByLevel(currentLevel);

        if(wordEntity != null) {
            gameEngine = new GameEngine(wordEntity.getWord(), wordEntity.getLetters());
            setupWordSlots(wordEntity.getWord());
            setupLetters(wordEntity.getLetters());
        }
    }

    private void setupWordSlots(String word) {
        wordContainer.removeAllViews();
        wordSlots.clear();

        for (int i = 0; i < word.length(); i++) {
            TextView tv = new TextView(this);
            tv.setText("_");
            tv.setTextSize(28);
            tv.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
            tv.setPadding(16, 16, 16, 16);
            tv.setGravity(android.view.Gravity.CENTER);
            tv.setBackgroundResource(R.drawable.slot_bg);

            wordContainer.addView(tv);
            wordSlots.add(tv);
        }
    }

    private void setupLetters(String letters) {
        lettersGrid.removeAllViews();
        String[] array = letters.split(",");

        for (String letter : array) {
            TextView tv = new TextView(this);
            tv.setText(letter);
            tv.setTextSize(24);
            tv.setPadding(32, 32, 32, 32);
            tv.setGravity(android.view.Gravity.CENTER);
            tv.setBackgroundResource(R.drawable.letter_bg);
            tv.setTextColor(getResources().getColor(android.R.color.black));

            tv.setOnClickListener(v -> {
                if(gameEngine.selectLetter(letter)) {
                    updateWordSlots();
                    tv.setEnabled(false);
                }

                if(gameEngine.isAnswerComplete()) {
                    if(gameEngine.isAnswerCorrect()) {
                        levelManager.saveCurrentLevel(levelManager.getCurrentLevel() + 1);
                        goToNextLevel();
                    } else {
                        gameEngine.reset();
                        resetWordSlots();
                        resetLetters();
                    }
                }
            });

            lettersGrid.addView(tv);
        }
    }

    private void updateWordSlots() {
        String userAnswer = gameEngine.getUserAnswer();
        for (int i = 0; i < wordSlots.size(); i++) {
            if(i < userAnswer.length()) {
                wordSlots.get(i).setText(String.valueOf(userAnswer.charAt(i)));
            } else {
                wordSlots.get(i).setText("_");
            }
        }
    }

    private void resetWordSlots() {
        for (TextView tv : wordSlots) tv.setText("_");
    }

    private void resetLetters() {
        setupLetters(gameEngine.getLettersString());
    }

    private void goToNextLevel() {
        int nextLevel = levelManager.getCurrentLevel();
        WordEntity nextWord = repository.getWordByLevel(nextLevel);

        if(nextWord != null) {
            gameEngine = new GameEngine(nextWord.getWord(), nextWord.getLetters());
            setupWordSlots(nextWord.getWord());
            setupLetters(nextWord.getLetters());
        } else {
            // پایان بازی یا نمایش پیغام "تمام مراحل تمام شد"
        }
    }
}
