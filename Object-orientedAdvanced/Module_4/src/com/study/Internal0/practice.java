package com.study.Internal0;

public class practice {
    private int a = 10;
    class Inner{
        private int a = 20;

        public void show(){
            int a = 30;
            System.out.println(a);
            System.out.println(this.a);
            System.out.println(practice.this.a);
        }
    }
}
