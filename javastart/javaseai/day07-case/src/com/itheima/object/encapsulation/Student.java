package com.itheima.object.encapsulation;

public class Student {
    private double score;

    public double getScore(){
        return this.score;
    }

    public void setScore(double score){
        this.score = score;
    }


    public void printPass(){
        System.out.println(score >= 60 ? "及格" : "不及格");
    }


}
