package com.itheima.object.javabean;
//学生操作类
public class StudentOpetator {
    private  Student student;

    public StudentOpetator(Student student) {
        this.student = student;
    }

    public void printgPass(){
        if(student.getScore() >= 60){
            System.out.println("及格");
        }else {
            System.out.println("不及格");
        }
    }
}
