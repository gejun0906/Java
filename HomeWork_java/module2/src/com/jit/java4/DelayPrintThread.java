package com.jit.java4;

import java.util.Random;

public class DelayPrintThread extends Thread {
    private int sleepTime;

    public DelayPrintThread() {
        Random random = new Random();
        sleepTime = random.nextInt(5) + 1;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(sleepTime * 1000);

                System.out.println("Thread " + this.getId() + " slept for " + sleepTime + " seconds");
            } catch (InterruptedException e) {
                System.out.println("Thread " + this.getId() + " interrupted");
                return;
            }
        }
    }
}
