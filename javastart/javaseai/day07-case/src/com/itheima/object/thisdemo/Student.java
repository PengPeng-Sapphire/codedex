package com.itheima.object.thisdemo;

public class Student {
    double score;
    public void printThis(){
        System.out.println(this);
    }
    public void printPass(double score){
        if(this.score > score){
            System.out.println("被录取");
        }else{
            System.out.println("未被录取");
        }
    }

}
