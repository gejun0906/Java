package com.jit.endTerm.Book;

public class book implements Ibook{
    private String name;
    private double price;

    public book(){}
    public book(String name, double price){
        this.name = name;
        this.price = price;
    }

    public void setName(String name){
        this.name = name;
    }

    @Override
    public String getName(){
        return name;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public double getPrice(){
        return price;
    }
}
