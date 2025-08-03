package com.jit.endTerm.Soybean;

public class Test {
    public static void main(String[] args) {
        System.out.println("花生豆浆");
        PeanutSoyMilk psm = new PeanutSoyMilk("花生");
        psm.make();

        System.out.println("纯豆浆");
        PureSoyMilk pm = new PureSoyMilk();
        pm.make();
    }
}
