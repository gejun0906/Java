package com.heima.practice4;

import com.heima.practice3.Cars;

public class phoneTest {
    public static void main(String[] args){
        Phone[] arr = new Phone[3];

        Phone ph1 = new Phone("小米", 2999, "白");
        Phone ph2 = new Phone("华为", 7999, "蓝");
        Phone ph3 = new Phone("苹果", 4999, "黑");

        arr[0] = ph1;
        arr[1] = ph2;
        arr[2] = ph3;

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            Phone phone = arr[i];
            sum = sum + phone.getPrice();
        }

        int arg = sum / arr.length;
        System.out.println(arg);
    }
}
