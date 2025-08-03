package com.jit.Interit2;

public class student extends person{
    public student(){
        super();  //使用super可以调用父类的构造方法
    }

    public student(String name, int age){
        super(name, age);
    }
}
