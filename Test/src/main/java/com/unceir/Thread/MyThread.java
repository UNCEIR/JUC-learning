package com.unceir.Thread;

public class MyThread extends Thread{

    @Override
    public  void run() {
        System.out.println("该线程启动了:01");
    }
    public static void main(String[] args) {
        MyThread myThread = new MyThread();
        MyThread myThread1 = new MyThread();
        myThread.start();
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        try {
            try {
                synchronized (myThread1){
                    myThread1.wait();
                    myThread1.notifyAll();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalMonitorStateException e) {
            throw new RuntimeException(e);
        }
    }


}
