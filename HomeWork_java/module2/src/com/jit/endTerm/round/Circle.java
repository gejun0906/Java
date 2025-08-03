package com.jit.endTerm.round;

public class Circle {
    private double r;
    public final double PI = 3.142;

    public Circle(){}
    public Circle(double r){
        this.r = r;
    }

    public void setR(double r) {
        this.r = r;
    }
    public double getR() {
        return r;
    }

    public double Circumference(double r){
        return 2 * PI * r;
    }
    public double Size(double r){
        return PI * r * r;
    }
}
