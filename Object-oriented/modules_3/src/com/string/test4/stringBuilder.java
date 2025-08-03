package com.string.test4;

public class stringBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("abc");

        //添加
        sb.append(1);
        sb.append("aaa");
        sb.append('c');

        //反转
        sb.reverse();

        //长度
        int len = sb.length();

        //变回字符串
        String str = sb.toString();

        //链式编程
        sb.append("aaa").append("bbb");
    }
}
