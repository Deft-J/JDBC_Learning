package com.coder.homework.homeworkday6.test;

import com.coder.entity.AccInfo;
import com.coder.homework.homeworkday6.dao.AccDao;
import com.coder.homework.homeworkday6.dao.impl.AccDaoImpl;

public class Transfer {
    public static void main(String[] args) {
        AccDao dao=new AccDaoImpl();
        AccInfo from=new AccInfo();
        from.setAcc("20230101");
        from.setName("李白");
        from.setBalance(5000);
        AccInfo to=new AccInfo();
        to.setAcc("20230102");
        to.setName("杜甫");
        dao.transfer(from,to);
    }
}
