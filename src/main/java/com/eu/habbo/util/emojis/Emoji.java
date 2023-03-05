package com.eu.habbo.util.emojis;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Emoji {
    private final int id;
    private final String key;

    public Emoji(ResultSet set) throws SQLException {
        this.id = set.getInt("id");
        this.key = set.getString("key");
    }

    public int getId() {
        return id;
    }

    public String getKey() {
        return key;
    }
}
