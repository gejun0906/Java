package com.study.Internal0;

public class Outer {

    private class Inner{

    }

    public Inner getInstance(){
        return new Inner();
    }
}
