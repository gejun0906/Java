package com.unusual.test1;

public class ExceptionDemo5 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        //try中遇到了问题，下面的代码不会执行，直接跳转到对应的catch中
        try{
            System.out.println(arr[1]);
            System.out.println(arr[10]);
            System.out.println("123");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("异常");
        }
        System.out.println("***");
    }
}
