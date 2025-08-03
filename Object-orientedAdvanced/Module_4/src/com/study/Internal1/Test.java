package com.study.Internal1;

import com.study.port.swim;

public class Test {
    public static void main(String[] args) {
        method(new Animal(){                          //继承关系，方法重写，创建对象
            @Override
            public void eat(){
                System.out.println("8");
            }
        });
        new Inter(){                            //实现关系，方法重写，创建对象
            @Override
            public void swim(){
                System.out.println("");
            }
        };
    }
    public static void method(Animal a){
        a.eat();
    }
}
