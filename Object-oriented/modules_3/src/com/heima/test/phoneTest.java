package com.heima.test;

public class phoneTest {
    public static void main(String[] args){
        phone p = new phone();

        p.brand = "小米";
        p.price = 3000;

        System.out.println(p.brand);
        System.out.println(p.price);

        p.call();
        p.playGame();
    }
}
