package com.coder;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestSelect {
    public static void main(String[] args) throws SQLException {
        Connection connection=DB.getConnection();
        Statement statement=connection.createStatement();
        String sql="select * from staff where name like '李%' order by age desc";
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            System.out.print(resultSet.getInt(1) + "\t");
            System.out.print(resultSet.getString(2) + "\t");
            System.out.print(resultSet.getString(3) + "\t");
            System.out.print(resultSet.getInt(4) + "\t");
            System.out.println(resultSet.getString(5) + "\t");
        }
        resultSet.close();
        statement.close();
        connection.close();
    }
}
