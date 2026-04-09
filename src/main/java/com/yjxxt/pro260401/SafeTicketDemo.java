package com.yjxxt.pro260401;

/**
 * @author harry
 * @data 2026/4/1
 * @description
 */
class safeTicket implements Runnable {
    private int tickets = 100;

    private synchronized boolean sellTicket(){
        if(tickets > 0){
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(Thread.currentThread().getName() + "正在卖第" + tickets + "张票");
            tickets--;
            return true;
        }else{
            return false;
        }
    }

    @Override
    public void run() {
        while(true){
            if (!sellTicket()){
                break;
            }
        }
    }
}
public class SafeTicketDemo {
    public static void main(String[] args) {
        safeTicket ticket = new safeTicket();

        Thread w1 = new Thread(ticket,"窗口1");
        Thread w2 = new Thread(ticket,"窗口2");
        Thread w3 = new Thread(ticket,"窗口3");

        w1.start();
        w2.start();
        w3.start();
    }
}
