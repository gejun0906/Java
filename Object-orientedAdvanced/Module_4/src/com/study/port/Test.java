package com.study.port;

public class Test {
    public static void main(String[] args) {
        frog f = new frog("zc",1);
        System.out.println(f.getName() + f.getAge());
        f.eat();
        f.swim();


    }
}
