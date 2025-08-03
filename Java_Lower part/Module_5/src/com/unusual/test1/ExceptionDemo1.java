package com.unusual.test1;
/*编译时异常：除了RuntimeException和它的子类，其他都是编译时异常。编译阶段进行处理
  运行时异常：RuntimeException本身和所有子类，编译阶段不报错，程序运行时出现

  异常时用来查询bug的关键参考信息
  可以作为方法内部的一种特殊返回值，通知调用者底层的执行情况

  JVM默认处理异常方式：把异常名称，原因，出现位置等输出在控制台。程序停止执行，*/
public class ExceptionDemo1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6,};
        try{
            System.out.println(arr[10]);//出现异常，创建一个ArrayIndexOutOfBoundsException对象，
                                        //new ArrayIndexOutOfBoundsException();
                                        //与catch（）中对比，看（）中是否可以接受这个对象
                                        //能被接收，异常被捕获，执行catch里对应代码，执行完毕，继续执行其他
        }catch (ArrayIndexOutOfBoundsException e){
            //出现异常，如何处理
            System.out.println("越界");
        }

        System.out.println("****");
    }
}
