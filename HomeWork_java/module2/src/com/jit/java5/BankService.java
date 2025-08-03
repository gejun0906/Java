package com.jit.java5;

import java.util.concurrent.atomic.AtomicInteger;

public class BankService implements Runnable {
    private static final int TOTAL_NORMAL_NUMBERS = 100;
    private static final int TOTAL_VIP_NUMBERS = 20;
    private static final int SWITCH_THRESHOLD = 20;

    private final String type;
    private final AtomicInteger counter;
    private final Object lock;
    private final boolean isVip;

    public BankService(String type, AtomicInteger counter, Object lock, boolean isVip) {
        this.type = type;
        this.counter = counter;
        this.lock = lock;
        this.isVip = isVip;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (lock) {
                if (isVip) {

                    if (counter.get() >= TOTAL_NORMAL_NUMBERS + TOTAL_VIP_NUMBERS) {
                        break;
                    }
                    if (counter.get() >= SWITCH_THRESHOLD && counter.get() < TOTAL_NORMAL_NUMBERS) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }

                    System.out.println("Calling VIP Number: " + counter.incrementAndGet());
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                } else {

                    if (counter.get() >= SWITCH_THRESHOLD) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }

                    System.out.println("Calling Normal Number: " + counter.incrementAndGet());
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }
}