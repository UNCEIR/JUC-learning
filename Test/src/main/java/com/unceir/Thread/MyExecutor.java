package com.unceir.Thread;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MyExecutor implements Runnable {
    @Override
    public void run() {
        System.out.println("该线程启动了:04");
    }

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(10); //创建线程数为10的固定大小的线程池

        for (int i = 0 ; i < 20 ; i++){
                executor.submit(new MyExecutor()); //提交任务到线程池去执行
        }
        executor.shutdown(); //关闭线程池
    }
}
