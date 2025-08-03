package com.jit.Polymorphism;

public class Administrator extends Person {
    @Override
    public void show(){
        System.out.println("管理员信息为：" + getName() + "," + getAge());
    }
}
