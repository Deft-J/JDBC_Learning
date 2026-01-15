package com.coder;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 统计所有未离职的员工总工资数
 */
public class TestSelect1 {
    public static void main(String[] args) throws SQLException {
        String sql="select sum(sal) from emp where depart=?";
        DBObject dbObject=DBUtil.executeQueryPrepared(sql,false);
        ResultSet resultSet=dbObject.getResultSet();
        if (resultSet.next()){
            float sumSal = resultSet.getFloat(1);
            System.out.println("总工资数:"+sumSal);
        }
        DBUtil.close(dbObject);
    }
}
