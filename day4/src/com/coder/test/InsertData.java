package com.coder.test;

import com.coder.util.DBUtil;

import java.util.*;

public class InsertData {
    public static void main(String[] args) {
        String sql="insert into acc_info values(default,?,?,?)";
        List<Map<Integer,Object>> list=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<2;i++){
            Map<Integer,Object> map=new HashMap<>();
            System.out.println("请输入账户，姓名，余额：");
            map.put(1,sc.next());
            map.put(2,sc.next());
            map.put(3,sc.nextInt());
            list.add(map);
        }
        DBUtil.executeBatch(sql,list);
    }
}
