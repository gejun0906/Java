package com.jit.Polymorphism1;

public class Test {
    public static void main(String[] args) {
        Aminal a = new Dog();
        System.out.println(a.name);
        //调用成员变量：编译看左边，运行看左边。
        //javac编译代码时，会看左边父类有没有这个变量，如果有，编译成功，否则失败。
        //java运行代码时，实际获得的就是左边父类成员变量的值。

        a.show();
        //调用成员方法：编译看左边，运行看右边。
        //javac编译代码时，会看左边父类有没有这个方法，有编译成功，否则失败。
        //java运行代码的时候，实际运行子类中的方法。

        //成员变量：在子类对象中，会把父类成员变量继承下来。
        //成员方法：如果子类对方法进行了重写，在虚方法表中会把父类方法进行覆盖。
    }
}

class Aminal{
    String name = "动物";

    public void show(){
        System.out.println("动物---show");
    }
}

class Dog extends Aminal{
    String name = "狗";
    @Override
    public void show(){
        System.out.println("狗---show");
    }
}