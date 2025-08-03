package com.algorithm.test2;

public class binarySearch {
    public static void main(String[] args) {
        int[] arr ={7,23,79,81,103,127,131,147};

        int key = search(arr,6);
        System.out.println(key);

    }

    public static int search(int[] arr, int num) {
        int min = 0;
        int max = arr.length - 1;

        while (true){
            if(min > max){
                return -1;
            }
            int mid = (min + max) / 2;
            /*int mid = min + ((num - arr[min]) / (arr[max] - arr[min])) * (max - min);
            插值查找，数据分布比较均匀*/
            if(arr[mid] > num){
                max = mid - 1;
            }else if(arr[mid] < num){
                min = mid + 1;
            }else{
                return mid;
            }
        }
    }
}
