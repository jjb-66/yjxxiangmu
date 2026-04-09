package com.yjxxt.pro260401;

import java.util.LinkedList;
import java.util.Queue;

/**
 * @author harry
 * @data 2026/4/1
 * @description
 */
class Storge{
    private final int MAX_SIZE = 10;
    private Queue<Integer> queue = new LinkedList<>();

    public synchronized void produce(){
        while (queue.size() >= MAX_SIZE){
            try {
                System.out.println("仓库已满,生产者等待");
                wait();
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }

        int num = (int) (Math.random() * 100);
        queue.offer(num);
        System.out.println("生产：" + num + "，当前库存：" + queue.size());

        notifyAll();
    }

    public synchronized void consume(){
        while (queue.isEmpty()){
            try {
                System.out.println("仓库为空，消费者等待");
                wait();
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }

        int num = queue.poll();
        System.out.println("消费："+ num + "，当前库存：" + queue.size());

        notifyAll();
    }
}
class Producer implements Runnable{
    private Storge storge;

    public Producer(Storge storge){
        this.storge = storge;
    }

    @Override
    public void run() {
        while (true){
            storge.produce();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
class Consumer implements Runnable{
    private Storge storge;

    public Consumer(Storge storge){
        this.storge = storge;
    }

    @Override
    public void run() {
        while (true){
            storge.consume();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}

public class ProducerConsumerDemo {
    public static void main(String[] args) {
        Storge storge = new Storge();

        new Thread(new Producer(storge),"生产者1").start();
        new Thread(new Producer(storge),"生产者2").start();

        new Thread(new Consumer(storge),"消费者1").start();
        new Thread(new Consumer(storge),"消费者2").start();
        new Thread(new Consumer(storge),"消费者3").start();
    }
}
