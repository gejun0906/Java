package com.algorithm.test1;

import java.util.ArrayList;

public class basicSearch_1 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();   /*创建一个新的 ArrayList 对象 list，
        用于存储找到的匹配元素的索引。ArrayList 是一个动态数组，可以存储整数类型的数据。*/
        int[] arr ={131,127,147,81,103,23,7,79,7};

        int a = 7;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == a){
                list.add(i);
            }
        }
        System.out.print(list + " ");
    }
}
