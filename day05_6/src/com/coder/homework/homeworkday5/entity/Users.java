package com.coder.homework.homeworkday5.entity;

import com.coder.util.IdType;
import com.coder.util.TableId;

import java.time.LocalDateTime;

public class Users {
    @TableId(IdType.UUID)
    private String id;
    private String name;
    private String password;
    private LocalDateTime lasttime;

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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getLasttime() {
        return lasttime;
    }

    public void setLasttime(LocalDateTime lasttime) {
        this.lasttime = lasttime;
    }

    @Override
    public String toString() {
        return "Users{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", lasttime=" + lasttime +
                '}';
    }
}
