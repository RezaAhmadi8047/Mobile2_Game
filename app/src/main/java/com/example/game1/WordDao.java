package com.example.game1;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
public interface WordDao {

    @Insert
    public void insertword(WordEntity word);

    @Query("SELECT * FROM words WHERE id = :id")
    WordEntity getWordById(int id);

    @Query("SELECT COUNT(*) FROM words")
    int getWordsCount();

}
