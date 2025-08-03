package com.study.Internal1;

public class Test2 {
    public static void main(String[] args) {
        //接口实现类对象，接口的多态
        Inter i = new Inter() {
            @Override
            public void swim() {
                System.out.println("*");
            }
        };

        i.swim();

        new Inter(){
            @Override
            public void swim(){
                System.out.println("*");
            }
        }.swim();
    }
}

//可以写在成员位置，也可以写在局部位置，
// 当方法的参数是接口或类时，
//传递接口实现类对象
// 如果实现类只使用一次，可以用匿名内部类简化代码。继承类类似。
