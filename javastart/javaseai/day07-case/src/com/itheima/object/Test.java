package com.itheima.object;

public class Test {

    public static void main(String[] args) {
        //目标：面向对象快速入门
        //创建学生对象
        Student s1 = new Student();
        s1.name = "boniu";
        s1.chinese = 100.0;
        s1.math = 10.0;
        s1.printTotalScore();


        Student s2 = new Student();
        s2.name = "bozai";
        s2.chinese = 90;
        s2.math = 90;
        s2.printTotalScore();

    }
}
