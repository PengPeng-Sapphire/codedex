package com.itheima.string;

public class StringDemo3 {
    public static void main(String[] args) {
        //String对象是不可变的
        String name = "黑马";
        System.out.println(name);
        name += "程序员";
        System.out.println(name);
        name += "波妞";
        System.out.println(name);
        System.out.println("______________________");

        //以双引号会给出的字符串常量存储在常量池中，且相同内容只会存储一份
        //节约内存
        String s1 = "abc";
        String s2 = "abc";
        //s1 和 s2 的地址相同
        System.out.println(s1 == s2);
        System.out.println("______________________");

        //使用new String来创建字符串对象，每次new出的对象地址不相同,放在堆内存中
       char[] chars = {'a', 'b', 'c'};
       String s3 = new String(chars);
       String s4 = new String(chars);
       System.out.println(s3 == s4);
        System.out.println("______________________");

    }
}
