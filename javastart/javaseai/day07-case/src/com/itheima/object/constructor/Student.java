package com.itheima.object.constructor;

public class Student {
    //无参数构造器
    public Student(){
        System.out.println("无参数构造器被触发执行了");
    }
    //有参数构造器
    public Student(String name, double score){
        System.out.println("有参数构造器被触发执行了");
    }

    //创建对象时，对象会去调用构造器
    //一单定义了有参数构造器，java就不会自动生成无参数构造器了，此时建议手写无参数构造器

}
