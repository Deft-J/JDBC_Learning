package com.coder.homework.homeworkday5.dao;

import com.coder.homework.homeworkday5.entity.Users;

public interface UsersDao {
    int save(Users user);
    boolean exists(String name);
    Users login(String name,String password);
    int update(Users user);
}
