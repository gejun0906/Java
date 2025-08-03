package com.jit.java4;

public class TwoThread {
    public static void main(String[] args) {
        DelayPrintThread thread1 = new DelayPrintThread();
        DelayPrintThread thread2 = new DelayPrintThread();

        thread1.start();
        thread2.start();

        try {
            System.out.println("Main thread sleeping for 10 seconds...");
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        thread1.interrupt();
        thread2.interrupt();

        System.out.println("Main thread finished");
    }
}