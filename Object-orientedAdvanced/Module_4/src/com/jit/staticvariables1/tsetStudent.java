package com.jit.staticvariables1;

import java.util.ArrayList;

public class tsetStudent {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Student stu1 = new Student("zc", 21,'?');
        Student stu2 = new Student("zzw", 20,'女');
        Student stu3 = new Student("zs", 22,'男');

        list.add(stu1);
        list.add(stu2);
        list.add(stu3);

        int maxAge = StudentUtil.getMax(list);
        System.out.println(maxAge);
    }
}
