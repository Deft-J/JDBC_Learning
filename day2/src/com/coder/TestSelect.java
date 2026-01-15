package com.coder;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 查询数据库中所有未离职的员工信息
 */
public class TestSelect {
    public static void main(String[] args) throws SQLException {
        String sql="select * from emp where depart=?";
        DBObject dbObject = DBUtil.executeQueryPrepared(sql, false);
        ResultSet resultSet=dbObject.getResultSet();
        while (resultSet.next()){
            for (int i = 1; i <7; i++) {
                System.out.print(resultSet.getString(i)+"\t");
            }
            System.out.println();
        }
        DBUtil.close(dbObject);
    }
}
