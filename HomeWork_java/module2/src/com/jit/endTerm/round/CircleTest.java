package com.jit.endTerm.round;

public class CircleTest {
    public static void main(String[] args){
        Circle c = new Circle(2);

        double circumference = c.Circumference(2);
        double size = c.Size(2);

        System.out.println(circumference);
        System.out.println(size);
    }
}
