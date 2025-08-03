package com.string.test3;

public class stringReverse {
    public static void main(String[] args) {
        String Arr = reverse("abc");
        System.out.println(Arr);
    }
    public static String reverse(String arr){
        String result = "";
        for (int i = arr.length() - 1; i >= 0; i--) {
            char c = arr.charAt(i);
            result = result + c;
        }
        return result;
    }
}
