package com.jit.java;


class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}


public class TestMyEx {
    private int x;

    public void setX(int x) {
        this.x = x;
    }

    public void f1() throws MyException {
        if (x == 13 || x == 4) {
            throw new MyException("除数不能为13或4");
        } else {
            System.out.println("100除以" + x + "的商为：" + (100 / x));
        }
    }

    public static void main(String[] args) {
        TestMyEx test = new TestMyEx();
        try {
            test.setX(4);
            test.f1();
        } catch (MyException e) {
            System.out.println(e.getMessage());
        }

        try {
            test.setX(5);
            test.f1();
        } catch (MyException e) {
            System.out.println(e.getMessage());
        }
    }
}