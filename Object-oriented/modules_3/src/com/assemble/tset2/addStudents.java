package com.assemble.tset2;

import java.util.ArrayList;

public class addStudents {
    public static void main(String[] args) {
        ArrayList<students> list = new ArrayList();

        students s1 = new students("zc", 25);
        students s2 = new students("zzw", 21);

        list.add(s1);
        list.add(s2);

        for (int i = 0; i < list.size(); i++) {
            students stu = list.get(i);
            System.out.println(stu.getName() + "," + stu.getAge());
        }
    }
}
