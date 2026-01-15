package com.coder;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TestUpdateAdr {
    public static void main(String[] args) throws SQLException {
        Connection connection=DB.getConnection();
        Statement statement=connection.createStatement();
        String sql="update staff set city='苏州',address='苏州工业园区' where city='扬州' ";
        statement.executeUpdate(sql);
        statement.close();
        connection.close();
    }
}
