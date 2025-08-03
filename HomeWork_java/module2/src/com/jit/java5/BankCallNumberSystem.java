package com.jit.java5;

import java.util.concurrent.atomic.AtomicInteger;

public class BankCallNumberSystem {
    public static void main(String[] args) {
        Object lock = new Object();
        AtomicInteger counter = new AtomicInteger(0);

        Thread normalThread = new Thread(new BankService("Normal", counter, lock, false));
        Thread vipThread = new Thread(new BankService("VIP", counter, lock, true));

        normalThread.start();
        vipThread.start();
    }
}