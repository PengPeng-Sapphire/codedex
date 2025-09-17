package com.itheima.define;

public class MethodDemo1 {
    public static void main(String[] args) {
        //封装功能代码
        int rs1 = sum(10,20);
        System.out.println(rs1);

        int rs2 = sum(20, 30);
        System.out.println(rs2);

    }
    public static int sum(int a, int b){
        int c = a + b;
        return c;

    }
}
