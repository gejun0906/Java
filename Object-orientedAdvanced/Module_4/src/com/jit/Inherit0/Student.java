package com.jit.Inherit0;

import com.sun.xml.internal.ws.api.model.wsdl.WSDLOutput;

public class Student {
    String name;
    int age;
    String school;
    //默认输出为传智大学
    public Student(){
        this(null, 0, "传智大学"); //表示默认输出，下方不能再有其他输出语句。
    }
    public Student(String name, int age, String school){
        this.name = name;
        this.age = age;
        this.school = school;
    }
}
