package com.heima.test2;

public class girlFriend {
    private String name;
    private int age;
    private String sex;

    public void setName(String n){
        name = n;
    }
    public String getName(){
        return name;
    }

    public void setAge(int a){
        if(a >= 18 && a <= 50){
            age = a;
        }else{
            System.out.println("错误");
        }
    }
    public int getAge(){
        return age;
    }

    public void setSex(String s){
        sex = s;
    }
    public String getSex(){
        return sex;
    }

    public void sleep(){
        System.out.println("睡觉");
    }
    public void eat(){
        System.out.println("吃饭");
    }
}
