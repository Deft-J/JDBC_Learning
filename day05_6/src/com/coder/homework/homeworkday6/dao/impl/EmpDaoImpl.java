package com.coder.homework.homeworkday6.dao.impl;

import com.coder.entity.Emp;
import com.coder.homework.homeworkday6.dao.EmpDao;
import com.coder.util.DBUtil;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.List;

public class EmpDaoImpl implements EmpDao {
    @Override
    public List<Emp> selectList() {
        DataSource dataSource= DBUtil.getDataSource();
        QueryRunner runner=new QueryRunner(dataSource);
        try {
            return runner.query("select * from emp",
                    new BeanListHandler<Emp>(Emp.class));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public int deleteByExample(Emp emp) {
        String sql="delete from emp where sal<? and hiredate>?";
        DataSource dataSource= DBUtil.getDataSource();
        QueryRunner runner=new QueryRunner(dataSource);
        try {
            return runner.update(sql,emp.getSal(),emp.getHiredate());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}
