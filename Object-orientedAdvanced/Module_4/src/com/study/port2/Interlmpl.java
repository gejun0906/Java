package com.study.port2;

public class Interlmpl implements InterA,InterB{
    @Override
    public void method(){
        System.out.println("重写抽象类");
    }

    @Override
    public void method1() {
        System.out.println("重写默认方法");
    }
}
