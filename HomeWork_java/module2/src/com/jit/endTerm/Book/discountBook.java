package com.jit.endTerm.Book;

public class discountBook extends book{
    public discountBook(String name, double price){
        super(name, price);
    }

    public double getDiscountPrice(){
        return getPrice() * 0.7;
    }

    public double getOrigianPrice(){
        return getPrice();
    }
}
