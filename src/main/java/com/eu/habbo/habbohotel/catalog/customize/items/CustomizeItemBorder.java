package com.eu.habbo.habbohotel.catalog.customize.items;


import com.eu.habbo.habbohotel.customize.Username.BorderName;
import com.eu.habbo.habbohotel.customize.Username.ColorName;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomizeItemBorder {
    private final int id;
    private final int pageId;
    private final String customizeName;
    private final BorderName borderName;
    private final int currency;
    private final int amount;
    private final String type;

    public CustomizeItemBorder(ResultSet set, BorderName borderName) throws SQLException {
        this.id = set.getInt("id");
        this.pageId = set.getInt("page_id");
        this.customizeName = set.getString("customize_name");
        this.borderName = borderName;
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

    public BorderName getBorderName() {
        return borderName;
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
