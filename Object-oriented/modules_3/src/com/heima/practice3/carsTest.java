package com.heima.practice3;
import java.util.Scanner;

public class carsTest {
    public static void main(String[] args){
        Cars[] arr = new Cars[3];
        Scanner sz = new Scanner(System.in);

        for (int i = 0; i < arr.length; i++) {
            Cars car = new Cars();
            System.out.println("品牌");
            String brand = sz.next();
            car.setBrand(brand);
            System.out.println("价格");
            int price = sz.nextInt();
            car.setPrice(price);
            System.out.println("颜色");
            String color = sz.next();
            car.setColor(color);
            arr[i] = car;  //将创建并设置好属性的 car 对象存入数组 arr 的第 i 个位置。
        }

        for (int i = 0; i < arr.length; i++) {
            Cars car = arr[i];
            System.out.println(car.getBrand() + car.getPrice() + car.getColor());
        }
    }
}
