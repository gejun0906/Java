package com.unusual.test1;

public class ExceptionDemo4 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        //try中异常没有被捕获，交给虚拟机处理，
        try{
            System.out.println(arr[0]);
        }catch (NullPointerException e){
            System.out.println("异常");
        }
        System.out.println("***");
    }
}
