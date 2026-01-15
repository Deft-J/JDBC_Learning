package com.coder;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TestTable {
    public static void main(String[] args) throws SQLException {
        Connection connection=DB.getConnection();
        Statement statement=connection.createStatement();
        String sql="create table staff(id int ,name varchar(50),city varchar(50),age int,address varchar(100))";
        statement.execute(sql);
        System.out.println("成功创建表");
        statement.close();
        connection.close();
    }
}
