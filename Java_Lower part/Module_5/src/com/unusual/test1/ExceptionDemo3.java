package com.unusual.test1;

public class ExceptionDemo3 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        //try中出现多个问题，写多个catch与之对应，如果异常之间存在父子关系，父类写在最下面
        //JDK7以后，catch可以捕获多个异常，用‘|’隔开，采用同种处理方式
        try{
            System.out.println(arr[0]);
            System.out.println(2/0);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("异常");
        }catch (ArithmeticException e){
            System.out.println("不为0");
        }catch (Exception e){

        }
        System.out.println("***");
    }
}
