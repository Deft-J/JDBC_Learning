package com.coder.homework.homeworkday5.entity;

import com.coder.entity.Emp;

import java.sql.Date;


public class EmpQuery extends Emp {
    private float hiSal;
    private float lowSal;
    private Date hiHiredate;
    private Date lowHiredate;

    public float getHiSal() {
        return hiSal;
    }

    public void setHiSal(float hiSal) {
        this.hiSal = hiSal;
    }

    public float getLowSal() {
        return lowSal;
    }

    public void setLowSal(float lowSal) {
        this.lowSal = lowSal;
    }

    public Date getHiHiredate() {
        return hiHiredate;
    }

    public void setHiHiredate(Date hiHiredate) {
        this.hiHiredate = hiHiredate;
    }

    public Date getLowHiredate() {
        return lowHiredate;
    }

    public void setLowHiredate(Date lowHiredate) {
        this.lowHiredate = lowHiredate;
    }

    @Override
    public String toString() {
        return super.toString()+"EmpQuery{" +
                "hiSal=" + hiSal +
                ", lowSal=" + lowSal +
                ", hiHiredate=" + hiHiredate +
                ", lowHiredate=" + lowHiredate +
                '}';
    }
}
