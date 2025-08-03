package com.study.abstractclass1;

public class Test {
    public static void main(String[] args) {
        Frog f = new Frog("zc",1);
        System.out.println(f.getName() + f.getAge());
        f.drink();
        f.eat();
    }
}
