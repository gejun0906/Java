package com.jit.endTerm.human;

public class Person extends Anthropoid{
    public Person(String status){
        super("人类");
    }

    @Override
    public void speak(){
        System.out.println("人类说：小样的，不错吗！");
    }

    public void think(){
        System.out.println("别说话！认真思考！");
    }
}
