package com.yjxxt.pro260313;

/**
 * @author harry
 * @data 2026/3/13
 * @description
 */
public class FibonacciRecursion {
    public static int fib(int n){
        if(n == 1 || n == 2){
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }
    public static int fibLoop(int n){
        if (n == 1 || n == 2){
            return 1;
        }

        int a = 1,b = 1;
        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("递归：fib("+ n + ")=" + fib(n));
        System.out.println("循环：fib("+ n + ")=" + fibLoop(n));

        long start = System.currentTimeMillis();
        fib(40);
        long mid = System.currentTimeMillis();
        fibLoop(40);
        long end = System.currentTimeMillis();

        System.out.println("递归耗时：" + (mid - start) + "毫秒");
        System.out.println("循环耗时：" + (end - mid) + "毫秒");
    }
}
