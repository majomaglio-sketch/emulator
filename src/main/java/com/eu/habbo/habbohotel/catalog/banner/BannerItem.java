package com.eu.habbo.habbohotel.catalog.banner;

import com.eu.habbo.habbohotel.customize.banner.Banner;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BannerItem {
    private final int id;
    private final Banner banner;
    private final String bannerName;
    private final int currency;
    private final int amount;

    public BannerItem(ResultSet set, Banner banner) throws SQLException {
        this.id = set.getInt("id");
        this.banner = banner;
        this.bannerName = set.getString("banner_name");
        this.currency = set.getInt("currency");
        this.amount = set.getInt("amount");
    }

    public Banner getBanner() {
        return banner;
    }

    public String getBannerName() {
        return bannerName;
    }

    public int getCurrency() {
        return currency;
    }

    public int getAmount() {
        return amount;
    }
}
