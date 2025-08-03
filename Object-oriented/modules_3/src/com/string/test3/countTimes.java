package com.string.test3;
import java.util.Scanner;

public class countTimes {
    public static void main(String[] args) {
        Scanner sz = new Scanner(System.in);
        String s = sz.next();

        int smallCount = 0;
        int bigCount = 0;
        int numCount = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(c > 'a' && c < 'z'){
                smallCount++;
            }else if(c > 'A' && c < 'Z'){
                bigCount++;
            }else if(c > '0' && c < '9'){
                numCount++;
            }
        }
        System.out.println(smallCount);
        System.out.println(bigCount);
        System.out.println(numCount);
    }
}
