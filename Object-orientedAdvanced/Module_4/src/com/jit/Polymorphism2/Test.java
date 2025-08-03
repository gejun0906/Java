package com.jit.Polymorphism2;

public class Test {
    public static void main(String[] args) {
        /*Person p1 = new Person("zc", 20);
        Dog g = new Dog(2, "黑");
        p1.keepPet(g, "骨头");

        Person p2 = new Person("zzw", 21);
        Cat c = new Cat(1, "白");
        p2.keepPet(c, "鱼");*/

        Person p = new Person("zc", 20);
        Dog g = new Dog(2, "黑");
        p.keepPet(g, "骨头");
        Cat c = new Cat(1, "白");
        p.keepPet(c, "鱼");

    }
}
