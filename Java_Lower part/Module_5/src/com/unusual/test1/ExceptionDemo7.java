package com.unusual.test1;

public class ExceptionDemo7 {
    public static void main(String[] args) {
        int[] arr = null;
        int max = 0;
        try {
            max = getMax(arr);
        } catch (NullPointerException e) {
            System.out.println("***");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("****");
        }
        System.out.println(max);
    }

    public static int getMax(int[] arr) /*throws NullPointerException,ArrayIndexOutOfBoundsException
    运行时异常可以省略不写*/{
        //手动创建一个异常对象，并把这个异常交给方法的调用者处理
        //方法会结束，下面的代码就不会执行了
        if(arr == null){
            throw new NullPointerException();
        }
        if(arr.length == 0){
            throw new ArrayIndexOutOfBoundsException();
        }

        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}

/*throws 写在方法定义处表示声明一个异常，告诉使用本方法会有哪些异常，编译时异常必须写，运行时异常可以不写
  throw 写在方法内，结束方法，手动抛出异常1对象，交给调用者，下面的代码不执行*/

