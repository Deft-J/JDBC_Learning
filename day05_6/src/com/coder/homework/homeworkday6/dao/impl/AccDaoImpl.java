package com.coder.homework.homeworkday6.dao.impl;

import com.coder.entity.AccInfo;
import com.coder.homework.homeworkday6.dao.AccDao;
import com.coder.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AccDaoImpl implements AccDao {
    @Override
    public void transfer(AccInfo from, AccInfo to) {
        Connection connection= DBUtil.getConnection();
        PreparedStatement statement=null;
        try {
            connection.setAutoCommit(false);
            String sql="update acc_info set balance=balance-? where acc=?";
            statement=connection.prepareStatement(sql);
            statement.setObject(1,from.getBalance());
            statement.setObject(2,from.getAcc());
            statement.executeUpdate();
            String sql1="update acc_info set balance=balance+? where acc=?";
            statement=connection.prepareStatement(sql1);
            statement.setObject(1,from.getBalance());
            statement.setObject(2,to.getAcc());
            statement.executeUpdate();
            int z=0/0;//模拟转账失败事务回滚
            String sql2="insert into acc_records values(default,?,?,?,2,now())";
            statement=connection.prepareStatement(sql2);
            statement.setObject(1,from.getAcc());
            statement.setObject(2,from.getName());
            statement.setObject(3,from.getBalance());
            statement.executeUpdate();
            String sql3="insert into acc_records values(default,?,?,?,1,now())";
            statement=connection.prepareStatement(sql3);
            statement.setObject(1,to.getAcc());
            statement.setObject(2,to.getName());
            statement.setObject(3,from.getBalance());
            statement.executeUpdate();

            connection.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                connection.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }


    }
}
