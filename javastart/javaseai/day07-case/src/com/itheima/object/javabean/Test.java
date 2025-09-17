package com.itheima.object.javabean;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("boniu");
        s1.setScore(99);
        System.out.println(s1.getName());
        System.out.println(s1.getScore());

        StudentOpetator operator = new StudentOpetator(s1);
        operator.printgPass();


    }
}
