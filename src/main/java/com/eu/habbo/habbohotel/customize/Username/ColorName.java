package com.eu.habbo.habbohotel.customize.Username;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ColorName {
    private int id;
    private String data;
    private int dataLenght;

    public ColorName(ResultSet set) throws SQLException {
        this.id = set.getInt("id");
        this.data = set.getString("data");
        this.dataLenght = (data.split(";").length);
    }

    public int getId() {
        return id;
    }

    public String getData() {
        return data;
    }

    public int getDataLenght() {
        return dataLenght;
    }
}
