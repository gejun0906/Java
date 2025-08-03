package com.heima.test2;

public class girlFriendTest {
    public static void main(String[] args){
        girlFriend gr1 = new girlFriend();

        gr1.setName("***");
        gr1.setAge(18);
        gr1.setSex("*");

        System.out.println(gr1.getName());
        System.out.println(gr1.getAge());
        System.out.println(gr1.getSex());

        gr1.sleep();
        gr1.eat();


    }
}
