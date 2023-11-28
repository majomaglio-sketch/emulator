package com.eu.habbo.habbohotel.customize.Username;

import java.sql.ResultSet;
import java.sql.SQLException;

public class IconName {
    private int id;
    private String data;

    public IconName(ResultSet set) throws SQLException {
        this.id = set.getInt("id");
        this.data = set.getString("data");
    }

    public int getId() {
        return id;
    }

    public String getData() {
        return data;
    }
}
