package com.jit.staticvariables1;

public class tsetArrayUtil {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5};

        String str = ArrayUtil.printArr(arr1);
        System.out.println(str);

        double[] arr2 = {1.2,1.5,2.3,3.4,4.4};
        double avg = ArrayUtil.getAverage(arr2);
        System.out.println(avg);
    }
}
