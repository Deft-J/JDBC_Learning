package com.coder.test;


import com.coder.util.DBUtil;

import java.io.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;

public class TestInsert {
    public static void main(String[] args) throws IOException {
        String sql="insert into team values(?,?,?,?)";
        List<Map<Integer,Object>> list=readData();
        DBUtil.executeBatch(sql,list);
    }


    public static List<Map<Integer,Object>> readData() throws IOException {
        BufferedReader br=new BufferedReader(new FileReader("d:/b/team_data.txt"));
        String str;
        List<Map<Integer,Object>> list=new ArrayList<>();
        int currentId = 1;
        while ((str=br.readLine())!=null){
            String[] strs=str.split(",");
            Map<Integer,Object> map=new TreeMap<>();
            map.put(1,currentId);
            map.put(2,strs[0]);
            map.put(3,strs[1]);
            map.put(4,strs[2]);
            list.add(map);
            currentId++;
        }
        br.close();
        return list;
    }

    public static void executeInsert() throws SQLException, IOException {
        Connection connection=null;
        String sql="insert into team values(?,?,?,?)";
        PreparedStatement ps=null;
        connection= DBUtil.getConnection();
        ps=connection.prepareStatement(sql);
        List<Map<Integer,Object>> list=readData();
        for(Map<Integer,Object> map:list){
            for(Map.Entry<Integer,Object> entry:map.entrySet()){
                ps.setObject(entry.getKey(),entry.getValue());
            }
            ps.addBatch();
        }
        ps.executeBatch();
        DBUtil.close(ps,connection);
    }
}
