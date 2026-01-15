package com.coder.dao;

import com.coder.util.DBObject;
import com.coder.util.DBUtil;
import com.coder.util.IdType;
import com.coder.util.TableId;

import java.lang.reflect.*;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.*;


public class BaseDao<T> {
    private Class<T> persistentClass;

    public BaseDao() {
        Type type = this.getClass().getGenericSuperclass();
        if (type instanceof ParameterizedType) {
            persistentClass = (Class<T>) ((ParameterizedType) type).getActualTypeArguments()[0];
        }
    }

    public int save(T entity) {
        Class<?> aClass = entity.getClass();
        Field[] declaredFields = aClass.getDeclaredFields();
        Object[] values = new Object[declaredFields.length];
        IdType idType = null;
        for (Field field : declaredFields) {
            TableId annotation = field.getAnnotation(TableId.class);
            if (annotation != null) {
                idType = annotation.value();
                break;
            }
        }
        StringBuilder sql = new StringBuilder("insert into ");
        sql.append(aClass.getSimpleName().toLowerCase(Locale.ROOT)).append("(");
        int index = 0;
        for (Field field : declaredFields) {
            sql.append(field.getName()).append(",");
            field.setAccessible(true);
            try {
                values[index++] = field.get(entity);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        sql.setCharAt(sql.length() - 1, ')');
        sql.append(" values (");
        for (int i = 0; i < declaredFields.length; i++) {
            sql.append("?,");
        }

        if (idType == IdType.UUID) {
            values[0] = UUID.randomUUID().toString().replace("-", "");
        } else if (idType == IdType.AUTO_INCREMENT) {
            int x = sql.indexOf("?");
            sql.replace(x, x + 1, "default");
            System.arraycopy(values, 1, values, 0, values.length - 1);
            values = Arrays.copyOf(values, values.length - 1);
        }
        sql.setCharAt(sql.length() - 1, ')');
        return DBUtil.executeUpdatePrepared(sql.toString(), values);
    }

    public int delete(Object id) {
        try {
            T entity = persistentClass.getDeclaredConstructor().newInstance();
            String name = persistentClass.getSimpleName();
            Field[] fields = entity.getClass().getDeclaredFields();
            String idFieldName = null;
            for (Field field : fields) {
                if (field.getName().contains("id") || field.getName().contains("Id")) {
                    idFieldName = field.getName();
                    break;
                }
            }
            String sql = "delete from " + name.toLowerCase(Locale.ROOT) + " where " + idFieldName + "=?";
            return DBUtil.executeUpdatePrepared(sql, id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int update(T entity) {
        Class<?> aClass = entity.getClass();
        Field[] fields = aClass.getDeclaredFields();
        Object[] values = new Object[fields.length];
        StringBuilder sql = new StringBuilder("update ");
        sql.append(aClass.getSimpleName().toLowerCase(Locale.ROOT)).append(" set ");
        String id = null;
        int index = 0;
        for (Field field : fields) {
            String fieldName = field.getName();
            String firstLetter = String.valueOf(fieldName.charAt(0)).toUpperCase(Locale.ROOT);
            Method method = null;
            try {
                if (field.getType().getSimpleName().equals("boolean"))
                    method = aClass.getDeclaredMethod("is" + firstLetter + fieldName.substring(1));
                else
                    method = aClass.getDeclaredMethod("get" + firstLetter + fieldName.substring(1));
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
            }
            if (fieldName.contains("id") || fieldName.contains("Id")) {
                id = fieldName;
            } else {
                sql.append(field.getName()).append("=?,");
            }
            try {
                values[index++] = method.invoke(entity);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e) {
                e.printStackTrace();
            }
        }
        Object t = values[0];
        System.arraycopy(values, 1, values, 0, values.length - 1);
        values[values.length - 1] = t;
        sql.setCharAt(sql.length() - 1, ' ');
        sql.append("where ").append(id).append("=?");
        return DBUtil.executeUpdatePrepared(sql.toString(), values);
    }
    public T selectId(Object id){
        StringBuilder sql=new StringBuilder("select ");
        T entity = null;
        Class<?> aClass = null;
        try {
            entity=persistentClass.getDeclaredConstructor().newInstance();
            aClass=entity.getClass();
            Field[] fields=aClass.getDeclaredFields();
            String idFieldName=null;
            for (Field field : fields) {
                String name = field.getName();
                sql.append(name).append(",");
            }
            for (Field field : fields) {
                String name = field.getName();
                if (name.contains("id") || name.contains("Id")){
                    idFieldName=name;
                    break;
                }
            }
            sql.setCharAt(sql.length()-1,' ');
            sql.append("from "+aClass.getSimpleName().toLowerCase(Locale.ROOT))
                    .append(" where ").append(idFieldName).append("=?");
        } catch (Exception e) {
            e.printStackTrace();
        }
        DBObject dbObject = DBUtil.executeQueryPrepared(sql.toString(), id);
        ResultSet resultSet=dbObject.getResultSet();
        ResultSetMetaData metaData= null;
        try {
            metaData = resultSet.getMetaData();
            int count=metaData.getColumnCount();
            if (resultSet.next()){
                for (int i = 0; i < count; i++) {
                    Object value=resultSet.getObject(i+1);
                    String colName=metaData.getColumnLabel(i+1);
                    Field field=aClass.getDeclaredField(colName);
                    field.setAccessible(true);
                    field.set(entity,value);
                }
                DBUtil.close(dbObject);
                return entity;
            }
        } catch (SQLException|NoSuchFieldException|IllegalAccessException e) {
            e.printStackTrace();
        }
        return null;
    }
    public List<T> selectList(){
        T entity=null;
        StringBuilder sql=new StringBuilder("select ");
        try {
            entity=persistentClass.getDeclaredConstructor().newInstance();
            Field[] fields=entity.getClass().getDeclaredFields();
            for (Field field : fields) {
                sql.append(field.getName()).append(",");
            }
            sql.setCharAt(sql.length()-1,' ');
            sql.append("from ").append(entity.getClass().getSimpleName().toLowerCase(Locale.ROOT));

        } catch (Exception e) {
            e.printStackTrace();
        }
        DBObject dbObject=DBUtil.executeQueryPrepared(sql.toString());
        ResultSet resultSet=dbObject.getResultSet();
        List<T> list=new ArrayList<>();
        try {
            ResultSetMetaData metaData=resultSet.getMetaData();
            int count=metaData.getColumnCount();
            while (resultSet.next()) {
                T t=persistentClass.getDeclaredConstructor().newInstance();
                for (int i = 0; i < count; i++) {
                    Object value=resultSet.getObject(i+1);
                    String colName=metaData.getColumnLabel(i+1);
                    Field field=t.getClass().getDeclaredField(colName);
                    field.setAccessible(true);
                    field.set(t,value);
                }
                list.add(t);
            }
            DBUtil.close(dbObject);
        } catch (SQLException | NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchFieldException e) {
            e.printStackTrace();
        }
        return list;
    }
}
