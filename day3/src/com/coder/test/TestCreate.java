package com.coder.test;

import com.coder.util.DBUtil;

public class TestCreate {
    public static void main(String[] args) {
        String sql="create table team (id varchar(32) primary key,name varchar(30)," +
                "locale varchar(255),founded date)";
        DBUtil.executeUpdate(sql);
    }
}
