package com.string.test3;

public class stringSplicing {
    public static void main(String[] args) {
        int[] arr ={1, 2, 3};
        String arr_arr = arrToString(arr);
        System.out.println(arr_arr);
    }
    public static String arrToString(int[] arr){
        StringBuilder sb = new StringBuilder();
        if(arr == null){
            return "";
        }
        if(arr.length == 0){
            return "[]";
        }

        /*String result = "[";
        for (int i = 0; i < arr.length; i++) {
            if(i == arr.length - 1){
                result = result + arr[i];
            }else{
                result = result + arr[i] + ",";
            }
        }
        result = result + "]";
        return result;*/

        sb.append("[");
        for (int i = 0; i < arr.length; i++) {
            if(i == arr.length - 1){
                sb.append(arr[i]);
            }else{
                sb.append(arr[i]).append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
