package com.example.game1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameEngine {

    private String correctWord;
    private List<String> letters;
    private List<String> userAnswer;

    public GameEngine(String word, String lettersString) {
        correctWord = word;
        letters = new ArrayList<>();
        userAnswer = new ArrayList<>();
        String[] array = lettersString.split(",");
        Collections.addAll(letters, array);
        Collections.shuffle(letters);
    }

    public boolean selectLetter(String letter) {
        if (userAnswer.size() >= correctWord.length()) return false;
        userAnswer.add(letter);
        return true;
    }

    public void removeLastLetter() {
        if (!userAnswer.isEmpty()) userAnswer.remove(userAnswer.size() - 1);
    }

    public String getUserAnswer() {
        StringBuilder builder = new StringBuilder();
        for (String s : userAnswer) builder.append(s);
        return builder.toString();
    }

    public boolean isAnswerComplete() {
        return userAnswer.size() == correctWord.length();
    }

    public boolean isAnswerCorrect() {
        return getUserAnswer().equals(correctWord);
    }

    public void reset() {
        userAnswer.clear();
    }

    public String getLettersString() {
        StringBuilder sb = new StringBuilder();
        for (String s : letters) sb.append(s).append(",");
        if (sb.length() > 0) sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    public List<String> getLetters() {
        return letters;
    }
}
