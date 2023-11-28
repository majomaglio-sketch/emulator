package com.eu.habbo.habbohotel.customize.Username;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BorderName {
    private int id;
    private String data;

    public BorderName(ResultSet set) throws SQLException {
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
