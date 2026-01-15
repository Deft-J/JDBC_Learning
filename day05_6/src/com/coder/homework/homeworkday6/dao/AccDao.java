package com.coder.homework.homeworkday6.dao;

import com.coder.entity.AccInfo;

public interface AccDao {
    void transfer(AccInfo from,AccInfo to);
}
