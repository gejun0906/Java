package com.jit.endTerm.Book;

public class Test {
    public static void main(String[] args){
        discountBook dcb = new discountBook("小说", 20);

        double origian = dcb.getOrigianPrice();
        double count = dcb.getDiscountPrice();

        System.out.println("书名：" + dcb.getName() + "原价：" + origian + "打折后：" + count);
    }

}
