package com.coder.dao;

import com.coder.entity.Emp;

import java.util.List;

public interface EmpDAO {
    int save(Emp emp);
    int delete(Object id);
    int update(Emp emp);
    Emp selectId(Object id);
    List<Emp> selectList();
}
