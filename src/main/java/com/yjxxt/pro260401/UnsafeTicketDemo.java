package com.yjxxt.pro260401;

/**
 * @author harry
 * @data 2026/4/1
 * @description
 */
class Ticket implements Runnable{
    private int ticket = 100;

    @Override
    public void run() {
        while (true){
            if (ticket > 0){
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e){
                    e.printStackTrace();
                }
                System.out.println(Thread.currentThread().getName() + "卖出第" + ticket-- + "张票");
            } else {
                break;
            }
        }
    }
}
public class UnsafeTicketDemo {
    public static void main(String[] args) {
        Ticket ticket = new Ticket();
        Thread w1 = new Thread(ticket,"窗口1");
        Thread w2 = new Thread(ticket,"窗口2");
        Thread w3 = new Thread(ticket,"窗口3");

        w1.start();
        w2.start();
        w3.start();
    }
}
