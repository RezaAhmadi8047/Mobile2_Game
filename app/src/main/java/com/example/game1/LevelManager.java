package com.example.game1;

import android.content.Context;
import android.content.SharedPreferences;

public class LevelManager {

    private static final String PREF_NAME = "game_pref";
    private static final String KEY_LEVEL = "current_level";

    private SharedPreferences preferences;

    public LevelManager(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public int getCurrentLevel() {
        return preferences.getInt(KEY_LEVEL, 1);
    }

    public void saveCurrentLevel(int level) {
        preferences.edit().putInt(KEY_LEVEL, level).apply();
    }
}

