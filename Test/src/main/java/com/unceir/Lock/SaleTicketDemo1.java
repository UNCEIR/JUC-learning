package com.unceir.Lock;

public class SaleTicketDemo1 {

    public static void main(String[] args) {
        // 并发：多线程操作同一个类，把资源丢进线程
        Ticket ticket = new Ticket();

        //@FunctionalInterface 函数式接口,jdk1.8 lambda表达式 (参数)-> {代码}
        new Thread( ()-> {
            for (int i = 0; i < 40; i++) {
                ticket.sale();
            }
        }, "A").start();

        new Thread( ()->{
            for (int i = 0; i < 40; i++) {
                ticket.sale();
            }
        }, "B").start();

        new Thread( ()-> {
            ticket.sale();
        }, "C").start();
    }
}

class Ticket {
    private int number = 50;

    // synchronized: 本质就是队列、锁
    public synchronized void sale() {
        if (number  > 0) {
            System.out.println(Thread.currentThread().getName() + "卖出了第" + (number --) + "票，剩余" + number);
        }
    }
}
