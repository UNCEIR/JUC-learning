package com.unceir.Lock;

public class AccountingSync2 implements Runnable{

    static AccountingSync2 object = new AccountingSync2();

    static int i = 0;

    @Override
    public void run() {
        synchronized (object){
            for (int j = 0; j < 10000; j++){
                i ++;
            }
        }
    }

    public static void main(String[] args) {
        Thread thread1 = new Thread(object);

        Thread thread2 = new Thread(object);

        thread1.start();thread2.start();

        try {
            thread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        try {
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(i);
    }
}
