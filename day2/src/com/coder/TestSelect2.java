package com.coder;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 统计所有男性未离职员工的平均工龄(精确到天数)
 */
public class TestSelect2 {
    public static void main(String[] args) throws SQLException {
        String sql="select round(avg(timestampdiff(day,hiredate,now()))) from emp " +
                "where gender=? and depart=?";
        DBObject dbObject=DBUtil.executeQueryPrepared(sql,"男",false);
        ResultSet resultSet=dbObject.getResultSet();
        if (resultSet.next()){
            System.out.println(resultSet.getInt(1));
        }
        DBUtil.close(dbObject);
    }
}
