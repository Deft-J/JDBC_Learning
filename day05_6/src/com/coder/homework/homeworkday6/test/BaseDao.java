package com.coder.homework.homeworkday6.test;

import com.coder.entity.Emp;
import com.coder.homework.homeworkday6.dao.EmpDao;
import com.coder.homework.homeworkday6.dao.impl.EmpDaoImplByBase;

import java.util.List;

public class BaseDao {
    public static void main(String[] args) {
        EmpDao dao=new EmpDaoImplByBase();
        List<Emp> emps = dao.selectList();
        emps.forEach(System.out::println);
    }
}
