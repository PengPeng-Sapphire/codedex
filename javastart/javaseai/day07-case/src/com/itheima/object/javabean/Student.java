package com.itheima.object.javabean;

//创建一个实体类
//用来保存数据
public class Student {
    //私有成员变量
    //为每个变量提供 get set方法
    private String name;
    private double score;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    //必须提供无参数构造器
    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public Student() {
    }
}
