package com.coder.test;

import com.coder.util.DBUtil;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class Transfer {
    public static void main(String[] args) throws SQLException {
        Connection con = DBUtil.getConnection();
        CallableStatement cstmt = con.prepareCall("{call transfer(?,?,?,?,?)}");
        cstmt.setObject(1,"20230101");
        cstmt.setObject(2,"20230102");
        cstmt.setObject(3,"李白");
        cstmt.setObject(4,"杜甫");
        cstmt.setObject(5,5000);
        cstmt.execute();
        DBUtil.close(cstmt,con);
    }
}
