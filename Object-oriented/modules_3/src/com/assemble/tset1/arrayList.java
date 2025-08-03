package com.assemble.tset1;
import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        //创建集合，添加引用数据类型
        ArrayList<String> list = new ArrayList<>();

        //添加
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        //删除
        boolean str = list.remove("aaa");
        String str1 = list.remove(1);
        //修改
        String str2  = list.set(1,"ddd");
        //查询
        String str3 = list.get(1);
        //遍历
        for (int i = 0; i < list.size(); i++) {
            list.get(i);
        }
    }
}
