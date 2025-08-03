package com.string.test4;

import java.util.StringJoiner;

public class stringJoiner {
    public static void main(String[] args) {
        StringJoiner sj = new StringJoiner(", ", "[", "]");

        //添加
        sj.add("aaa");

        //所有字符的个数
        sj.length();

        //
        String str = sj.toString();
    }
}
