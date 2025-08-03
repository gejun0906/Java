package com.jit.staticvariables;

public class studentTest {
    public static void main(String[] args) {
        students.teacherName = "阿伟老师";
        students s1 = new students();
        s1.setName("zc");
        s1.setAge(25);
        s1.setGender('女');

        s1.study();
        s1.show();

        students s2 = new students();
        s2.setName("zzw");
        s2.setAge(21);
        s2.setGender('?');

        s2.study();
        s2.show();
    }
}
