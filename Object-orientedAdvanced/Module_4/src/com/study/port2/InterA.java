package com.study.port2;

public interface InterA {
    public abstract void method();

    public default void method1(){  //在接口中定义默认方法，用default修饰
        System.out.println("默认方法");
    }
}
//如果实现了多个接口，其中存在相同名字的默认方法，子类必须对该方法进行重写
