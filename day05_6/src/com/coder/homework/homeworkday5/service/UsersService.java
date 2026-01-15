package com.coder.homework.homeworkday5.service;

import com.coder.homework.homeworkday5.IdUtil;
import com.coder.homework.homeworkday5.dao.UsersDao;
import com.coder.homework.homeworkday5.dao.impl.UserDaoImpl;
import com.coder.homework.homeworkday5.entity.Users;

import java.util.Scanner;

public class UsersService {
    public void reg(){
        UsersDao dao=new UserDaoImpl();
        Scanner scanner=new Scanner(System.in);
        System.out.println("请录入帐号");
        String name=scanner.next();
        while (true){
            boolean b = dao.exists(name);
            if (b){
                System.out.println("帐号已存在，请重新录入");
                name=scanner.next();
            }else{
                System.out.println("帐号可以注册");
                break;
            }
        }
        System.out.println("请录入密码");
        String password=scanner.next();
        Users user=new Users();
        user.setId(IdUtil.getId());
        user.setName(name);
        user.setPassword(password);
        dao.save(user);
    }
    public void login(){
        Scanner scanner=new Scanner(System.in);
        System.out.println("请输入用户名");
        String name=scanner.next();
        System.out.println("请输入密码");
        String password=scanner.next();
        UsersDao dao=new UserDaoImpl();
        Users user = dao.login(name, password);
        if (user==null){
            System.out.println("登录失败");
        }else{
            System.out.println("登录成功");
            dao.update(user);
        }
    }
}
