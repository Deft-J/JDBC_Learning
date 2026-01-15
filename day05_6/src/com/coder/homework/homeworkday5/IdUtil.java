package com.coder.homework.homeworkday5;

import java.util.UUID;

public class IdUtil {
    public static String getId(){
        return UUID.randomUUID().toString().replace("-","");
    }
}
