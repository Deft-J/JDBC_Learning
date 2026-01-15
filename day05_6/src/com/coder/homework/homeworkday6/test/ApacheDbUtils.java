package com.coder.homework.homeworkday6.test;

import com.coder.entity.Emp;
import com.coder.homework.homeworkday6.dao.EmpDao;
import com.coder.homework.homeworkday6.dao.impl.EmpDaoImpl;

import java.sql.Date;

public class ApacheDbUtils {
    public static void main(String[] args) {
        EmpDao dao=new EmpDaoImpl();
        Emp emp=new Emp();
        emp.setSal(5000);
        emp.setHiredate(Date.valueOf("2023-01-25"));
        int i = dao.deleteByExample(emp);
        System.out.println("i = " + i);
    }
}
