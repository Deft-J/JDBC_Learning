package com.coder;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ResourceBundle;

public class DB {
    public static Connection getConnection() {
        try{
            ResourceBundle bundle=ResourceBundle.getBundle("db");
            String driver=bundle.getString("jdbc.driver");
            String user=bundle.getString("jdbc.user");
            String password=bundle.getString("jdbc.password");
            String url=bundle.getString("jdbc.url");
            Class.forName(driver);
            return DriverManager.getConnection(url,user,password);
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
