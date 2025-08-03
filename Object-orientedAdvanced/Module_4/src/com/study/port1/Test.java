package com.study.port1;

public class Test {
    public static void main(String[] args) {
        TTcoach tt = new TTcoach("zs",25);
        System.out.println(tt.getName() + tt.getAge());
        tt.teach();
        tt.speak();

        Bathlete b = new Bathlete();
        b.setName("ls");
        b.setAge(30);
        System.out.println(b.getName() + b.getAge());
        b.study();

    }
}
