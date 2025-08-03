package com.study.port3;

public class InterImpl implements Inter{
    @Override
    public void method(){

    }

    public static void show(){}  //不是重写接口中的静态方法，是InterImpl中的新方法
}
