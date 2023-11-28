package com.eu.habbo.habbohotel.catalog.banner;

import com.eu.habbo.habbohotel.customize.banner.Banner;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

public class BannerItems {
    private final int pageId;
    private final HashMap<Integer, BannerItem> bannersItems;

    public BannerItems(ResultSet set, Banner banner) throws SQLException {
        this.bannersItems = new HashMap<>();

        this.pageId = set.getInt("page_id");
        this.bannersItems.put(set.getInt("id"), new BannerItem(set, banner));
    }

    public void addBannerItem(ResultSet set, Banner banner) throws SQLException {
        int itemId = set.getInt("id");
        this.bannersItems.put(itemId, new BannerItem(set, banner));
    }

    public int getPageId() {
        return pageId;
    }

    public HashMap<Integer, BannerItem> getBannersItems() {
        return bannersItems;
    }
}
