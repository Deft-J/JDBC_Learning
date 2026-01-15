package com.coder;

public class TestCreate {
    public static void main(String[] args) {
        String sql="create table emp(id varchar(32) primary key ,name varchar(30)" +
                ",gender varchar(10),depart bit,sal float,hiredate date)";
        DBUtil.executeUpdate(sql);
    }
}
