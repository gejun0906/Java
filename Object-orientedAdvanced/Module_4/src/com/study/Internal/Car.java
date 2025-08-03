package com.study.Internal;

public class Car {
    String name;
    int age;
    char color;

    public void show(){
        System.out.println(name);

        Engine e = new Engine();
        System.out.println(e.engineAge);
    }

    class Engine{
        String engineName;
        String engineAge;

    }
}
 //内部类可以直接访问外部类成员，包括私有，外部类访问内部类成员，必须创建对象。

//static class 类名        静态内部类
//只能访问外部类的静态变量和静态方法，访问非静态需要创建外部类的对象
//创建静态内部类对象的格式：Outer.Inner oi = new Outer.Inner();
//调用静态方法格式：Outer.Inner.方法名();
//public class Outer(){
//    static class Inner{
//        public void show1(){}
//        public static void show2(){}
//    }
//}
//oi.show1();
//Outer.Inner.show2();
// 局部内部类：定义在方法里面，无法直接使用，需要在方法内部创建对象，
// 可以直接访问外部类成员，也可以访问方法内的局部变量。



