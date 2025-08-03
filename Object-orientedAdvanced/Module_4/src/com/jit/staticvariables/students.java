package com.jit.staticvariables;

public class students {
    private String name;
    private int age;
    private char gender;
    public static String teacherName; //静态变量

    public students(){}

    public students(String name, int age, char gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }
    //
    public void study(){
        System.out.println(name + "学习");
    }
    public void show(){
        System.out.println(name + ", " + age + ", " + gender + ", " + teacherName);
    }
}
