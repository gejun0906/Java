package com.jit.Polymorphism;

public class Student extends Person{
    @Override
    public void show(){
        System.out.println("学生信息为：" + getName() + "," + getAge());
    }
}
