package com.coder.test;

import com.coder.util.DBUtil;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class TestUpdate {
    public static void main(String[] args) throws IOException {
        URL url = new URL("https://cn.bing.com/images/search?view=detailV2&ccid=hmyae0A5&id=560DDF0E58B6EB972E9015" +
                "099C0C8B361F97696D&thid=OIP.hmyae0A5ZQXGRo6g5lnxEgHaEK&mediaurl=https%3A%2F%2Fpic.dmjnb.com%2Fpic%2F08f" +
                "2225a376b6dceb5293cbe7b87327d&exph=717&expw=1275&q=%E6%B9%96%E4%BA%BA%E9%98%9Flogo&FORM=IRPRST&ck=FF1A1" +
                "D01EC3A4F67CA3B02A6B5565587&selectedIndex=1&itb=0&cw=1912&ch=969&ajaxhist=0&ajaxserp=0");
        URLConnection urlConnection=url.openConnection();
        InputStream in=urlConnection.getInputStream();
        String sql="update team set logo=? where name=?";
        DBUtil.executeUpdatePrepared(sql,in,"湖人队");
    }
}
