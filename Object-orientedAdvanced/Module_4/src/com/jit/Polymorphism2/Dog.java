package com.jit.Polymorphism2;

public class Dog extends Animal{
    public Dog(){}

    public Dog(int age, String color){
        super(age, color);
    }
    @Override
    public void eat(String something){
        System.out.println(getAge() + "岁的" + getColor() + "色的狗" + "吃" + something);
    }

    public void lookHome(){
        System.out.println("看家");
    }
}
