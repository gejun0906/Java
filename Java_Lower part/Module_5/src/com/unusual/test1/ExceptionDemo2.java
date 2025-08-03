package com.unusual.test1;

public class ExceptionDemo2 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        //try中没有问题，执行try中代码，catch中不执行，只有出现异常才执行catch中代码
        try{
            System.out.println(arr[0]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("异常");
        }
        System.out.println("***");
    }
}
