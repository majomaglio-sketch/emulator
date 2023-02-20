package com.eu.habbo.util.emojis;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.permissions.Rank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmojiManager {
    private static Logger LOGGER = LoggerFactory.getLogger(EmojiManager.class);
    private List<Emoji> emojis = new ArrayList<>();

    public EmojiManager(){
        this.loadEmojis();
        LOGGER.info("Emojis loaded!");
    }

    public void loadEmojis(){
        this.emojis.clear();

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); Statement statement = connection.createStatement(); ResultSet set = statement.executeQuery("SELECT * FROM emojis ORDER BY id")) {
            while (set.next()) {
                this.emojis.add(new Emoji(set));
            }
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
        }
    }

    public List<Emoji> getEmojis() {
        return emojis;
    }
}
