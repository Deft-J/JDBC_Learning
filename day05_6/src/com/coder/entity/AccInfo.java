package com.coder.entity;


public class AccInfo {
    private Integer id;
    private String acc;
    private String name;
    private Integer balance;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAcc() {
        return acc;
    }

    public void setAcc(String acc) {
        this.acc = acc;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getBalance() {
        return balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "AccInfo{" +
                "id=" + id +
                ", acc='" + acc + '\'' +
                ", name='" + name + '\'' +
                ", balance=" + balance +
                '}';
    }
}
