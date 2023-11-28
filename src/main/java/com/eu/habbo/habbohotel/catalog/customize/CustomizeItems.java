package com.eu.habbo.habbohotel.catalog.customize;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.customize.items.CustomizeItemBackground;
import com.eu.habbo.habbohotel.catalog.customize.items.CustomizeItemBorder;
import com.eu.habbo.habbohotel.catalog.customize.items.CustomizeItemColor;
import com.eu.habbo.habbohotel.catalog.customize.items.CustomizeItemIcon;
import com.eu.habbo.habbohotel.customize.Username.Background;
import com.eu.habbo.habbohotel.customize.Username.BorderName;
import com.eu.habbo.habbohotel.customize.Username.ColorName;
import com.eu.habbo.habbohotel.customize.Username.IconName;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class CustomizeItems {
    private final HashMap<Integer, CustomizeItemColor> customizeColorsItems;
    private final HashMap<Integer, CustomizeItemIcon> customizeIconsItems;
    private final HashMap<Integer, CustomizeItemBackground> customizeBackgroundItems;
    private final HashMap<Integer, CustomizeItemBorder> customizeBorderItems;
    private final Logger LOGGER = LoggerFactory.getLogger(CustomizeItems.class.getName());

    public CustomizeItems(){
        this.customizeColorsItems = new HashMap<>();
        this.customizeIconsItems = new HashMap<>();
        this.customizeBackgroundItems = new HashMap<>();
        this.customizeBorderItems = new HashMap<>();
    }

    public void loadOfferCustomize() {
        this.customizeColorsItems.clear();
        this.customizeIconsItems.clear();
        this.customizeBackgroundItems.clear();
        this.customizeBorderItems.clear();

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); Statement statement = connection.createStatement();
             ResultSet set = statement.executeQuery("SELECT * FROM catalog_customize ORDER BY id")) {
            while (set.next()) {
                String customizeType = set.getString("type");

                switch (customizeType.toUpperCase(Locale.ROOT)){
                    case "COLOR":
                        ColorName colorName = Emulator.getGameEnvironment().getCustomizeManager().getColorName(set.getInt("customize_id"));

                        if(colorName != null){
                            this.customizeColorsItems.put(set.getInt("id"), new CustomizeItemColor(set, colorName));
                        }
                        break;
                    case "ICON":
                        IconName iconName = Emulator.getGameEnvironment().getCustomizeManager().getIconName(set.getInt("customize_id"));

                        if(iconName != null){
                            this.customizeIconsItems.put(set.getInt("id"), new CustomizeItemIcon(set, iconName));
                        }
                        break;
                    case "BACKGROUND":
                        Background backgroundName = Emulator.getGameEnvironment().getCustomizeManager().getBackground(set.getInt("customize_id"));

                        if(backgroundName != null){
                            this.customizeBackgroundItems.put(set.getInt("id"), new CustomizeItemBackground(set, backgroundName));
                        }
                        break;
                    case "BORDER":
                        BorderName borderName = Emulator.getGameEnvironment().getCustomizeManager().getBorderName(set.getInt("customize_id"));

                        if(borderName != null){
                            this.customizeBorderItems.put(set.getInt("id"), new CustomizeItemBorder(set, borderName));
                        }
                        break;
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
        }
    }

    public List<CustomizeItemColor> getItemsColorsByPageId(int pageId){
         List<CustomizeItemColor> items = new ArrayList<>();

         for (CustomizeItemColor item : this.customizeColorsItems.values()){
             if(item.getPageId() == pageId){
                 items.add(item);
             }
         }

         return items;
    }

    public List<CustomizeItemIcon> getItemsIconsByPageId(int pageId){
        List<CustomizeItemIcon> items = new ArrayList<>();

        for (CustomizeItemIcon item : this.customizeIconsItems.values()){
            if(item.getPageId() == pageId){
                items.add(item);
            }
        }

        return items;
    }

    public List<CustomizeItemBackground> getItemsBackgroundsByPageId(int pageId){
        List<CustomizeItemBackground> items = new ArrayList<>();

        for (CustomizeItemBackground item : this.customizeBackgroundItems.values()){
            if(item.getPageId() == pageId){
                items.add(item);
            }
        }

        return items;
    }

    public List<CustomizeItemBorder> getItemsBordersByPageId(int pageId){
        List<CustomizeItemBorder> items = new ArrayList<>();

        for (CustomizeItemBorder item : this.customizeBorderItems.values()){
            if(item.getPageId() == pageId){
                items.add(item);
            }
        }

        return items;
    }

    public CustomizeItemColor getItemColor(int itemColorId){
        return this.customizeColorsItems.get(itemColorId);
    }

    public CustomizeItemIcon getItemIcon(int itemIconId){
        return this.customizeIconsItems.get(itemIconId);
    }

    public CustomizeItemBackground getItemBackgroundId(int itemBackgroundId){
        return this.customizeBackgroundItems.get(itemBackgroundId);
    }

    public CustomizeItemBorder getItemBorderId(int itemBorderId){
        return this.customizeBorderItems.get(itemBorderId);
    }
}
