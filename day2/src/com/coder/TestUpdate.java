package com.coder;

/**
 * 将所有工龄超过3年的未离职员工，工资上调300元
 */
public class TestUpdate {
    public static void main(String[] args) {
        String sql="update emp set sal=sal+? where  timestampdiff(YEAR, hiredate, now()) > ?  " +
                "and depart=?";
        DBUtil.executeUpdatePrepared(sql,300,3,false);
    }
}
