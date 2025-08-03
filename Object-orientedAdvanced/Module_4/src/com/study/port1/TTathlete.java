package com.study.port1;

public class TTathlete extends Athlete implements english{
    public TTathlete(){}
    public TTathlete(String name, int age){
        super(name, age);
    }

    @Override
    public void study(){
        System.out.println("学打乒乓球");
    }

    @Override
    public void speak(){
        System.out.println("说英语");
    }
}
