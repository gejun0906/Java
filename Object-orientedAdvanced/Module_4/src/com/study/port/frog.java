package com.study.port;

public class frog extends Animal implements swim {
    public frog(){}
    public frog(String name, int age){
        super(name, age);
    }

    @Override
    public void eat(){
        System.out.println("吃虫子");
    }

    @Override
    public void swim(){
        System.out.println("蛙泳");
    }
}
