package com.eu.habbo.habbohotel.customize;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.customize.Username.Background;
import com.eu.habbo.habbohotel.customize.Username.BorderName;
import com.eu.habbo.habbohotel.customize.Username.ColorName;
import com.eu.habbo.habbohotel.customize.Username.IconName;
import com.eu.habbo.habbohotel.customize.banner.Banner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import com.google.common.base.Splitter;

public class CustomizeManager {
    private final Map<Integer, Banner> banners;
    private final Map<Integer, ColorName> colorNameMap;
    private final Map<Integer, IconName> iconNameMap;
    private final Map<Integer, Background> backgroundMap;
    private final Map<Integer, BorderName> borderNameMap;
    private final Logger LOGGER = LoggerFactory.getLogger(CustomizeManager.class.getName());

    public CustomizeManager(){
        long millis = System.currentTimeMillis();
        this.banners = new HashMap<>();

        this.colorNameMap = new HashMap<>();
        this.iconNameMap = new HashMap<>();
        this.backgroundMap = new HashMap<>();
        this.borderNameMap = new HashMap<>();

        this.initialize();
        LOGGER.info("Customize Manager -> Loaded! (" + (System.currentTimeMillis() - millis) + " MS)");
    }

    public synchronized void initialize() {
        this.loadBanners();
        this.loadCustomizeUsername();
    }

    public void dispose(){
        this.banners.clear();
        this.colorNameMap.clear();
        this.iconNameMap.clear();
        this.backgroundMap.clear();
        this.borderNameMap.clear();

        LOGGER.info("Customize Handler -> Disposed!");
    }

    public void loadBanners(){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); Statement statement = connection.createStatement()) {
            try (ResultSet set = statement.executeQuery("SELECT * FROM banners ORDER BY id")) {
                while (set.next()) {
                    try {
                        this.banners.put(set.getInt("id"), new Banner(set));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        //Banner Default
        this.banners.put(0, new Banner(0, "banner0"));

        LOGGER.info("Loaded " + this.banners.size() + " Banners!");
    }

    public void loadCustomizeUsername(){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); Statement statement = connection.createStatement()) {
            try (ResultSet set = statement.executeQuery("SELECT * FROM customize_colors ORDER BY id")) {
                while (set.next()) {
                    try {
                        this.colorNameMap.put(set.getInt("id"), new ColorName(set));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); Statement statement = connection.createStatement()) {
            try (ResultSet set = statement.executeQuery("SELECT * FROM customize_icons ORDER BY id")) {
                while (set.next()) {
                    try {
                        this.iconNameMap.put(set.getInt("id"), new IconName(set));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); Statement statement = connection.createStatement()) {
            try (ResultSet set = statement.executeQuery("SELECT * FROM customize_background ORDER BY id")) {
                while (set.next()) {
                    try {
                        this.backgroundMap.put(set.getInt("id"), new Background(set));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); Statement statement = connection.createStatement()) {
            try (ResultSet set = statement.executeQuery("SELECT * FROM customize_borders ORDER BY id")) {
                while (set.next()) {
                    try {
                        this.borderNameMap.put(set.getInt("id"), new BorderName(set));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        LOGGER.info("Loaded Username customize!");

    }

    public Banner getBanner(int id) {
        return this.banners.get(id);
    }

    public ColorName getColorName(int id){
        return this.colorNameMap.get(id);
    }

    public IconName getIconName(int id){
        return this.iconNameMap.get(id);
    }

    public Background getBackground(int id){
        return this.backgroundMap.get(id);
    }

    public BorderName getBorderName(int id){
        return this.borderNameMap.get(id);
    }

    public static String colouredUsername(String username, ColorName colourName) {
        return "<font color=\"" + colourName.getData() + "\">" + username + "</font>";
    }

    public static String colouredUsername(String username, String colourName) {
        return "<font color=\"" + colourName + "\">" + username + "</font>";
    }

    public static String colouredUsernameWithBorder(BorderName borderName, String username, String colorUsername){
        return "<span style=\"display: inline-block; position: relative;\">" +
                "<strong style=\"color: transparent; z-index: -1; text-shadow: " +
                    "1px 1px 0 " + borderName.getData() +", " +
                    "-1px 1px 0 "+ borderName.getData() +", " +
                    "1px -1px 0 "+ borderName.getData() +", " +
                    "-1px -1px 0 "+ borderName.getData() +", " +
                    "0px 1px 0 "+ borderName.getData() +", " +
                    "0px -1px 0 "+ borderName.getData() +", " +
                    "-1px 0px 0 "+ borderName.getData() +", " +
                    "1px 0px 0 "+ borderName.getData() +", " +
                    "2px 2px 0 "+ borderName.getData() +", " +
                    "-2px 2px 0 "+ borderName.getData() +", " +
                    "2px -2px 0 "+ borderName.getData() +", " +
                    "-2px -2px 0 "+ borderName.getData() +", " +
                    "0px 2px 0 "+ borderName.getData() +", " +
                    "0px -2px 0 "+ borderName.getData() +", " +
                    "-2px 0px 0 "+ borderName.getData() +", " +
                    "2px 0px 0 "+ borderName.getData() +", " +
                    "1px 2px 0 "+ borderName.getData() +", " +
                    "-1px 2px 0 "+ borderName.getData() +", " +
                    "1px -2px 0 "+ borderName.getData() +", " +
                    "-1px -2px 0 "+ borderName.getData() +", " +
                    "2px 1px 0 "+ borderName.getData() +", " +
                    "-2px 1px 0 "+ borderName.getData() +", " +
                    "2px -1px 0 "+ borderName.getData() +", " +
                    "-2px -1px 0 "+ borderName.getData() +";" +
                    "\">"+
                colorUsername+
                "</strong>"+
                 "</span>";
    }

    public static String mixedColours(String username, ColorName mixedColor) {
        if (mixedColor == null)
            return null;

        if (mixedColor.getDataLenght() == 1){
            return colouredUsername(username, mixedColor);
        }

        StringBuilder mixed = new StringBuilder();
        Iterable<String> strings = Splitter.fixedLength(1).split(username);
        String[] colours = mixedColor.getData().split(";");
        int count = 0;

        for (String token : strings) {
            mixed.append(colouredUsername(token, colours[count]));
            if (count != mixedColor.getDataLenght() - 1) {
                count++;
                continue;
            }
            count = 0;
        }

        return mixed.toString();
    }
}
