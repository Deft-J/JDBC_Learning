package com.coder.homework.homeworkday5.dao.impl;

import com.coder.dao.BaseDao;
import com.coder.homework.homeworkday5.dao.UsersDao;
import com.coder.homework.homeworkday5.entity.Users;
import com.coder.util.DBObject;
import com.coder.util.DBUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;


public class UserDaoImpl extends BaseDao<Users> implements UsersDao {
    @Override
    public boolean exists(String name) {
        String sql = "select name from users where name=?";
        DBObject dbObject = DBUtil.executeQueryPrepared(sql, name);
        boolean b = false;
        ResultSet resultSet = dbObject.getResultSet();
        try {
            if (resultSet.next())
                b = true;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(dbObject);
        }
        return b;
    }

    @Override
    public Users login(String name, String password) {
        String sql = "select * from users where name=? and password=?";
        DBObject dbObject = DBUtil.executeQueryPrepared(sql, name, password);
        ResultSet resultSet = dbObject.getResultSet();
        try {
            if (resultSet.next()) {
                Users user = new Users();
                user.setId(resultSet.getString(1));
                user.setName(resultSet.getString(2));
                user.setPassword(resultSet.getString(3));
                Timestamp timestamp = resultSet.getTimestamp(4);
                if (timestamp != null)
                    user.setLasttime(timestamp.toLocalDateTime());
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(dbObject);
        }
        return null;
    }

    @Override
    public int update(Users user) {
        LocalDateTime dateTime = LocalDateTime.of(2023, 1, 1, 10, 10, 30);
        String sql = "update users set lasttime=? where id=?";
        return DBUtil.executeUpdatePrepared(sql, dateTime, user.getId());
    }
}
