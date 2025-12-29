package com.example.game1;

import androidx.room.Database;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "words")
public class WordEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String word;

    public String letters;

    public WordEntity(String word, String letters) {
        this.word = word;
        this.letters = letters;
    }

    public String getWord() {
        return word;
    }

    public String getLetters() {
        return letters;
    }

    public void setId(int id) {
        this.id = id;
    }
}
