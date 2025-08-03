package com.study.port1;

public class Bathlete extends Athlete{
    public Bathlete(){}
    public Bathlete(String name, int age){
        super(name, age);
    }

    @Override
    public void study(){
        System.out.println("学打篮球");
    }
}
