package com.eu.habbo.habbohotel.catalog.customize.items;

import com.eu.habbo.habbohotel.customize.Username.Background;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomizeItemBackground {
    private final int id;
    private final int pageId;
    private final String customizeName;
    private final Background backgroundName;
    private final int currency;
    private final int amount;
    private final String type;

    public CustomizeItemBackground(ResultSet set, Background backgroundName) throws SQLException {
        this.id = set.getInt("id");
        this.pageId = set.getInt("page_id");
        this.customizeName = set.getString("customize_name");
        this.backgroundName = backgroundName;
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

    public Background getBackgroundName() {
        return backgroundName;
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
