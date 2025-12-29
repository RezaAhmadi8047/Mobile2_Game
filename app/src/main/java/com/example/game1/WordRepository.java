package com.example.game1;

import android.content.Context;

public class WordRepository {

    private WordDao wordDao;

    public WordRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        wordDao = db.wordDao();
    }

    public WordEntity getWordByLevel(int level) {
        return wordDao.getWordById(level);
    }

    public int getTotalLevels() {
        return wordDao.getWordsCount();
    }
}

