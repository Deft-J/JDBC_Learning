package com.coder.homework.homeworkday6.dao.impl;

import com.coder.dao.BaseDao;
import com.coder.entity.Emp;
import com.coder.homework.homeworkday6.dao.EmpDao;

public class EmpDaoImplByBase extends BaseDao<Emp> implements EmpDao {
    @Override
    public int deleteByExample(Emp emp) {
        return 0;
    }
}
