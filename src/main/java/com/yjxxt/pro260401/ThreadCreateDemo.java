package com.yjxxt.pro260401;

/**
 * @author harry
 * @data 2026/4/1
 * @description
 */
class MyThread extends Thread{
    public String name;
    public MyThread(String name){
        this.name = name;
    }
    @Override
    public void run() {
        for (int i = 1; i<=5; i++){
            System.out.println(name+"运行:"+i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
class MyRunnable implements Runnable{
    private String name;
    public MyRunnable(String name){
        this.name = name;
    }
    @Override
    public void run() {
        for (int i = 1; i<=5; i++){
            System.out.println(name+"运行:"+i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class ThreadCreateDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("线程A");
        MyThread t2 = new MyThread("线程B");
        t1.start();
        t2.start();

        Thread t3 = new Thread(new MyRunnable("线程C"));
        Thread t4 = new Thread(new MyRunnable("线程D"));
        t3.start();
        t4.start();

        new Thread(new Runnable() {
            @Override
            public void run(){
                System.out.println("匿名线程执行");
            }
        }).start();

        new Thread(() -> {
            System.out.println("Lambda线程执行");
        }).start();

        System.out.println("main线程结束");
    }
}
