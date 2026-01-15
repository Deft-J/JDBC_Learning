package com.coder.homework.homeworkday6.dao;

import com.coder.entity.Emp;

import java.util.List;

public interface EmpDao {
    List<Emp> selectList();
    int deleteByExample(Emp emp);
}
