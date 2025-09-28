package com.unceir.Thread;

public class MyRunnable implements Runnable{
    @Override
    public void run() {
        System.out.println("该线程启动了:02");
    }

    public static void main(String[] args) {
        MyRunnable myRunnable = new MyRunnable();
        Thread t = new Thread(myRunnable);
        t.start();
        Thread currentThread = Thread.currentThread();
        System.out.println(currentThread);
    }
}
