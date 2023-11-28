package com.eu.habbo.habbohotel.customize.Username;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Background {
    private int id;
    private String data;

    public Background(ResultSet set) throws SQLException {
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
