package com.study.port1;

public class TTcoach extends Coach implements english{
    public TTcoach(){}
    public TTcoach(String name, int age){
        super(name, age);
    }

    @Override
    public void teach(){
        System.out.println("教打乒乓球");
    }

    @Override
    public void speak(){
        System.out.println("说英语");
    }
}
