package com.eu.habbo.habbohotel.users;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.customize.Username.Background;
import com.eu.habbo.habbohotel.customize.Username.BorderName;
import com.eu.habbo.habbohotel.customize.Username.ColorName;
import com.eu.habbo.habbohotel.customize.Username.IconName;
import com.eu.habbo.habbohotel.customize.banner.Banner;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class HabboCustomize {
    private HabboInfo habboInfo;
    private Map<Integer, Banner> banners;
    private Map<Integer, ColorName> colorNameMap;
    private Map<Integer, IconName> iconNameMap;
    private Map<Integer, Background> backgroundMap;
    private Map<Integer, BorderName> borderNameMap;

    public HabboCustomize(HabboInfo habboInfo){
        this.habboInfo = habboInfo;
        this.banners = new ConcurrentHashMap<>();
        this.loadBanners();

        this.colorNameMap = new ConcurrentHashMap<>();
        this.iconNameMap = new ConcurrentHashMap<>();
        this.backgroundMap = new ConcurrentHashMap<>();
        this.borderNameMap = new ConcurrentHashMap<>();
        this.loadUsernameCustomize();
    }

    public void loadBanners(){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM users_banner WHERE user_id = ?")) {
            statement.setInt(1, habboInfo.getId());

            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    try {
                        Banner banner = Emulator.getGameEnvironment().getCustomizeManager().getBanner(set.getInt("banner_id"));

                        if(banner != null){
                            this.banners.put(banner.getId(), banner);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean hasBanner(int bannerId){
        return this.banners.containsKey(bannerId);
    }

    public boolean addBanner(int bannerId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("INSERT INTO users_banner (user_id, banner_id) VALUES (?, ?)")) {

            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, bannerId);
            statement.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeBanner(int bannerId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM users_banner WHERE user_id = ? AND banner_id = ? LIMIT 1")) {
            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, bannerId);
            statement.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public Map<Integer, Banner> getBanners() {
        return banners;
    }

    public void loadUsernameCustomize(){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM users_color_name WHERE user_id = ?")) {
            statement.setInt(1, habboInfo.getId());

            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    try {
                        ColorName colorName = Emulator.getGameEnvironment().getCustomizeManager().getColorName(set.getInt("color_id"));

                        if(colorName != null){
                            this.colorNameMap.put(colorName.getId(), colorName);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM users_icon_name WHERE user_id = ?")) {
            statement.setInt(1, habboInfo.getId());

            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    try {
                        IconName iconName = Emulator.getGameEnvironment().getCustomizeManager().getIconName(set.getInt("icon_id"));

                        if(iconName != null){
                            this.iconNameMap.put(iconName.getId(), iconName);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM users_background_name WHERE user_id = ?")) {
            statement.setInt(1, habboInfo.getId());

            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    try {
                        Background background = Emulator.getGameEnvironment().getCustomizeManager().getBackground(set.getInt("background_id"));

                        if(background != null){
                            this.backgroundMap.put(background.getId(), background);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM users_border_name WHERE user_id = ?")) {
            statement.setInt(1, habboInfo.getId());

            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    try {
                        BorderName borderName = Emulator.getGameEnvironment().getCustomizeManager().getBorderName(set.getInt("border_id"));

                        if(borderName != null){
                            this.borderNameMap.put(borderName.getId(), borderName);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean addColorName(int colorNameId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("INSERT INTO users_color_name (user_id, color_id) VALUES (?, ?)")) {

            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, colorNameId);
            statement.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeNameColor(int colorId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM users_color_name WHERE user_id = ? AND color_id = ? LIMIT 1")) {
            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, colorId);
            statement.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean addIconName(int iconId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("INSERT INTO users_icon_name (user_id, icon_id) VALUES (?, ?)")) {

            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, iconId);
            statement.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeIconName(int iconId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM users_icon_name WHERE user_id = ? AND icon_id = ? LIMIT 1")) {
            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, iconId);
            statement.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean addBackground(int backgroundId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("INSERT INTO users_background_name (user_id, background_id) VALUES (?, ?)")) {

            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, backgroundId);
            statement.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeBackgroundId(int backgroundId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM users_background_name WHERE user_id = ? AND background_id = ? LIMIT 1")) {
            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, backgroundId);
            statement.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean addBorderName(int borderId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("INSERT INTO users_border_name (user_id, border_id) VALUES (?, ?)")) {

            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, borderId);
            statement.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean removeBorderName(int borderId){
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM users_border_name WHERE user_id = ? AND border_id = ? LIMIT 1")) {
            statement.setInt(1, this.habboInfo.getId());
            statement.setInt(2, borderId);
            statement.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public Map<Integer, Background> getBackgroundMap() {
        return backgroundMap;
    }

    public Map<Integer, ColorName> getColorNameMap() {
        return colorNameMap;
    }

    public Map<Integer, IconName> getIconNameMap() {
        return iconNameMap;
    }

    public Map<Integer, BorderName> getBorderNameMap(){
        return borderNameMap;
    }

    public boolean hasColorName(int colorId){
        return this.colorNameMap.containsKey(colorId);
    }

    public boolean hasIconName(int iconId){
        return this.iconNameMap.containsKey(iconId);
    }

    public boolean hasBackground(int backgroundId){
        return this.backgroundMap.containsKey(backgroundId);
    }

    public boolean hasBorderName(int borderId){
        return this.borderNameMap.containsKey(borderId);
    }
}
