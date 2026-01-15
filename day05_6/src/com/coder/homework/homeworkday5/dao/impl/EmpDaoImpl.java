package com.coder.homework.homeworkday5.dao.impl;

import com.coder.entity.Emp;
import com.coder.homework.homeworkday5.StringUtil;
import com.coder.homework.homeworkday5.dao.EmpDao;
import com.coder.homework.homeworkday5.entity.EmpQuery;
import com.coder.util.DBObject;
import com.coder.util.DBUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class EmpDaoImpl implements EmpDao {
    @Override
    public List<Emp> selectByExample(EmpQuery emp) {
        String sql="select * from emp where 1=1";
        if (StringUtil.isNotEmpty(emp.getName())){
            sql+=" and name like '%"+emp.getName()+"%'";
        }
        if (StringUtil.isNotEmpty(emp.getGender())){
            sql+=" and gender='"+emp.getGender()+"'";
        }
        if (emp.isDepart()!=null){
            sql+=" and depart="+emp.isDepart();
        }
        if (emp.getHiSal()!=0){
            sql+=" and sal<="+emp.getHiSal();
        }
        if (emp.getLowSal()!=0){
            sql+=" and sal>="+emp.getLowSal();
        }
        if (emp.getHiHiredate()!=null){
            sql+=" and hiredate<='"+emp.getHiHiredate()+"'";
        }
        if (emp.getLowHiredate()!=null){
            sql+=" and hiredate>='"+emp.getLowHiredate()+"'";
        }
        DBObject dbObject = DBUtil.executeQueryPrepared(sql);
        ResultSet resultSet = dbObject.getResultSet();
        List<Emp> list=new ArrayList<>();
        try {
            while (resultSet.next()) {
                Emp e=new Emp();
                e.setId(resultSet.getString(1));
                e.setName(resultSet.getString(2));
                e.setGender(resultSet.getString(3));
                e.setDepart(resultSet.getBoolean(4));
                e.setSal(resultSet.getFloat(5));
                e.setHiredate(resultSet.getDate(6));
                list.add(e);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            DBUtil.close(dbObject);
        }
        return list;
    }
}
