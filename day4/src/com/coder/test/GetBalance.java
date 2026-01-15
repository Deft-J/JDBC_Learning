package com.coder.test;

import com.coder.util.DBUtil;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class GetBalance {
    public static void main(String[] args) throws SQLException {
        Connection con = DBUtil.getConnection();
        CallableStatement cstmt = con.prepareCall("{?=call getBalance(?)}");
        cstmt.registerOutParameter(1, Types.INTEGER);
        cstmt.setString(2,"20230102");
        cstmt.execute();
        System.out.println(cstmt.getInt(1));
        DBUtil.close(cstmt,con);

    }
}
