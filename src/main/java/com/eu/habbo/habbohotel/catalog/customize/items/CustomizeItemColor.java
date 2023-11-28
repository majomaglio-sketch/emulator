package com.eu.habbo.habbohotel.catalog.customize.items;


import com.eu.habbo.habbohotel.customize.Username.ColorName;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomizeItemColor {
    private final int id;
    private final int pageId;
    private final String customizeName;
    private final ColorName colorName;
    private final int currency;
    private final int amount;
    private final String type;

    public CustomizeItemColor(ResultSet set, ColorName colorName) throws SQLException {
        this.id = set.getInt("id");
        this.pageId = set.getInt("page_id");
        this.customizeName = set.getString("customize_name");
        this.colorName = colorName;
        this.currency = set.getInt("currency");
        this.amount = set.getInt("amount");
        this.type = set.getString("type");
    }

    public int getId() {
        return id;
    }

    public int getPageId() {
        return pageId;
    }

    public String getCustomizeName() {
        return customizeName;
    }

    public ColorName getColorName() {
        return colorName;
    }

    public int getCurrency() {
        return currency;
    }

    public int getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }
}
