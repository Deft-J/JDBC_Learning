package com.coder.homework.homeworkday5.dao;

import com.coder.entity.Emp;
import com.coder.homework.homeworkday5.entity.EmpQuery;

import java.util.List;

public interface EmpDao {
    List<Emp> selectByExample(EmpQuery emp);
}
