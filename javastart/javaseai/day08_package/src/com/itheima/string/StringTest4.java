package com.itheima.string;

import java.util.Scanner;

public class StringTest4 {
    public static void main(String[] args) {
        //开发一个登录界面
        for (int i = 0; i < 3; i++) {
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入登录名称：");
            String loginName = sc.next();
            System.out.println("请输入登录密码");
            String passWord = sc.next();
            boolean rs = login(loginName,passWord);
            if(rs){
                System.out.println("登录成功");
                break;
            }else {
                System.out.println("登录名或密码错误");
            }
        }
    }



    public static boolean login(String loginName,String passWord){
        //准备正确的账号密码
        String okLoginName = "itheima";
        String okPassWord  = "123456";

//        if(okLoginName.equals(loginName) && okPassWord.equals(passWord)){
//            return true;
//        }else {
//            return false;
//        }
        return  okLoginName.equals(loginName) && okPassWord.equals(passWord);
    }
}
