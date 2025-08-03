package com.algorithm.test5;

import java.util.Stack;

/*public class quickSorting {
    public static void main(String[] args) {
        int[] arr = {6,1,2,7,9,3,4,5,10,8};

        quicksort(arr, 0, arr.length - 1);

        for (int i = 0; i < arr.length - 1; i++) {
            System.out.print(arr[i]);
        }

    }
    public static void quicksort(int[] arr, int i, int j){
        int start = i;
        int end = j;
        //递归出口
        if(start > end){
            return;
        }
        int baseNum = arr[i];

        while (start != end){
            while (true){
                if(end <= start || arr[end] < baseNum){
                    break;
                }
                end--;
            }
            while (true){
                if(start >= end || arr[start] > baseNum){
                    break;
                }
                start++;
            }
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        int key = arr[i];
        arr[i] = arr[start];
        arr[start] = key;

        quicksort(arr, i, start - 1);
        quicksort(arr, end + 1, j);
    }
}*/
//非递归
public class quickSorting {

    // 快速排序非递归实现
    public static void quickSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        // 使用栈保存待排序子数组的边界
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        stack.push(arr.length - 1);

        while (!stack.isEmpty()) {
            int high = stack.pop();
            int low = stack.pop();

            if (low >= high) {
                continue;
            }

            int pivotIndex = partition(arr, low, high);

            // 将左子数组边界压入栈
            if (pivotIndex - 1 > low) {
                stack.push(low);
                stack.push(pivotIndex - 1);
            }

            // 将右子数组边界压入栈
            if (pivotIndex + 1 < high) {
                stack.push(pivotIndex + 1);
                stack.push(high);
            }
        }
    }

    // 分区函数
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // 选择最后一个元素作为基准
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    // 交换数组元素
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 测试代码
    public static void main(String[] args) {
        int[] arr = {10, 7, 8, 9, 1, 5, 3, 2, 4, 6};

        System.out.println("排序前数组:");
        printArray(arr);

        quickSort(arr);

        System.out.println("\n排序后数组:");
        printArray(arr);
    }

    // 打印数组
    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

//指针