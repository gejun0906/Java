package com.jit.endTerm.human;

public class Anthropoid {
    private String status;

    public Anthropoid(){}
    public Anthropoid(String status){
        this.status = status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public String getStatus(){
        return status;
    }

    public void speak(){
        System.out.println("祖先说：咿咿呀呀......");
    }
}
