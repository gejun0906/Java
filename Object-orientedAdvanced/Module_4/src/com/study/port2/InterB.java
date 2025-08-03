package com.study.port2;

public interface InterB {
    public abstract void method();

    public default void method1(){
        System.out.println("默认方法");
    }
}
