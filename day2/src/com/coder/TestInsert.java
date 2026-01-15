package com.coder;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class TestInsert {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 4; i++) {
            System.out.println("请输入第" + (i + 1) + "个人的信息");
            System.out.println("请输入id：");
            String id=sc.next();
            System.out.println("请输入姓名:");
            String name = sc.next();
            System.out.println("请输入性别:");
            String gender = sc.next();
            System.out.println("是否离职:");
            boolean depart=sc.nextBoolean();
            System.out.println("请输入工资：");
            float sal=sc.nextFloat();
            System.out.println("请输入入职日期：");
            String hiredate=sc.next();
            long time= new SimpleDateFormat("yyyy-MM-dd").parse(hiredate).getTime();
            Date date = new Date(time);
            String sql="insert into emp values(?,?,?,?,?,?)";
            DBUtil.executeUpdatePrepared(sql,id,name,gender,depart,sal,date);
        }
    }
}
