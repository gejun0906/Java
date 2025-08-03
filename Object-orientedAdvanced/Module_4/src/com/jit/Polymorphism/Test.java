package com.jit.Polymorphism;

public class Test {
    public static void main(String[] args) {
        Student stu = new Student();
        stu.setName("zc");
        stu.setAge(20);

        Teacher t = new Teacher();
        t.setName("zs");
        t.setAge(40);

        Administrator ad = new Administrator();
        ad.setName("zzw");
        ad.setAge(21);

        register(stu);
        register(t);
        register(ad);
    }
    public static void register(Person p){  //有继承关系，有父类引用指向子类对象，有方法重写
        p.show();
    }
}
