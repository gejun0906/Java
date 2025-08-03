package com.algorithm.test2;
public class FibonacciSearch {

    // 斐波那契查找
    public static int fibonacciSearch(int[] arr, int x) {
        return fibonacciSearchHelper(arr, x, 0, arr.length - 1, 0, 1);
    }

    // 递归辅助方法
    private static int fibonacciSearchHelper(int[] arr, int x, int low, int high, int fibM, int fibMm1) {
        // 计算下一个斐波那契数
        int fibMm2 = fibM - fibMm1;
        if (fibMm2 > high - low) {
            fibM = fibMm1;
            fibMm1 = fibMm2;
            fibMm2 = fibM - fibMm1;
        }

        if (fibM == 1) {
            return arr[low] == x ? low : -1;
        }

        int i = low + (high - low) - fibMm1;
        if (arr[i] < x) {
            return fibonacciSearchHelper(arr, x, i + 1, high, fibMm1, fibMm2);
        } else if (arr[i] > x) {
            return fibonacciSearchHelper(arr, x, low, i - 1, fibMm2, fibMm1);
        } else {
            return i;
        }
    }

    public static void main(String[] args) {
        int[] arr = {10, 22, 35, 40, 45, 50, 80, 82, 85, 90, 100};
        int x = 82;

        int result = fibonacciSearch(arr, x);

        if (result == -1) {
            System.out.println("Element is not present in the array");
        } else {
            System.out.println("Element is present at index " + result);
        }
    }
}