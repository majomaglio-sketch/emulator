package com.eu.habbo.habbohotel.customize.banner;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Banner {
    private int id;
    private String bannerCode;

    public Banner(ResultSet set) throws SQLException {
        this.id = set.getInt("id");
        this.bannerCode = set.getString("banner_code");
    }

    public Banner(int id, String bannerCode) {
        this.id = id;
        this.bannerCode = bannerCode;
    }

    public int getId() {
        return id;
    }

    public String getBannerCode() {
        return bannerCode;
    }
}
