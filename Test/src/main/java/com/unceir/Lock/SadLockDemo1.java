package com.unceir.Lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SadLockDemo1 {

    public  void performSynchronisedTask() {
        synchronized (this) {
            // 需要同步的操作
            System.out.println("获取悲观锁1");

        }
    }

    Lock lock =  new ReentrantLock();

    public void save(){
        lock.lock();
        System.out.println("获取悲观锁2");
        lock.unlock();
    }

    public static void main(String[] args) {
        SadLockDemo1 sadLockDemo1 = new SadLockDemo1();
        sadLockDemo1.performSynchronisedTask();
        sadLockDemo1.save();
    }
}
