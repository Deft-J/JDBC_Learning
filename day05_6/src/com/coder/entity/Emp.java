package com.coder.entity;

import com.coder.util.IdType;
import com.coder.util.TableId;

import java.sql.Date;

public class Emp {
    @TableId(IdType.UUID)
    private String id;
    private String name;
    private String gender;
    private Boolean depart;
    private float sal;
    private Date hiredate;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Boolean isDepart() {
        return depart;
    }

    public void setDepart(Boolean depart) {
        this.depart = depart;
    }

    public float getSal() {
        return sal;
    }

    public void setSal(float sal) {
        this.sal = sal;
    }

    public Date getHiredate() {
        return hiredate;
    }

    public void setHiredate(Date hiredate) {
        this.hiredate = hiredate;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", depart=" + depart +
                ", sal=" + sal +
                ", hiredate=" + hiredate +
                '}';
    }
}
