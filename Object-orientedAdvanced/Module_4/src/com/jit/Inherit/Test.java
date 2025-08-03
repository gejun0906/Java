package com.jit.Inherit;

public class Test {
    public static void main(String[] args) {
        Husky hu = new Husky();
        hu.eat();
        hu.drink();
        hu.lookhouse();
        hu.breakHouse();

        LiHua lh = new LiHua();
        lh.eat();
        lh.drink();
        lh.catchMouse();
    }
}
