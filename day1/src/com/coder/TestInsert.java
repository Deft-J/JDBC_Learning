package com.coder;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class TestInsert {
    public static void main(String[] args) throws SQLException {
        Connection connection=DB.getConnection();
        Statement statement=connection.createStatement();
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i < 4; i++) {
            System.out.println("请输入第" + (i + 1) + "个人的信息");
            System.out.println("请输入id：");
            int id=sc.nextInt();
            System.out.println("请输入姓名:");
            String name = sc.next();
            System.out.println("请输入城市:");
            String city = sc.next();
            System.out.println("请输入年龄:");
            int age = sc.nextInt();
            System.out.println("请输入地址:");
            String address = sc.next();
            String sql = "insert into staff values('"+id+"','" + name + "','"
                    + city + "'," + age + ",'" + address + "')";
            statement.executeUpdate(sql);
        }
        statement.close();
        connection.close();
    }
}
