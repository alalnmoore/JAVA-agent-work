package com.cskaoyan.test1.serveice;

import com.cskaoyan.test1.bean.User;

public class ServiceTest {

    public static void main(String[] args) {

        System.out.println("这是一个springboot项目");

        User user = User.builder()
                .age(18)
                .sex("女")
                .name("小明")
                .build();

        String string = user.toString();
        System.out.println(string);
    }

}
