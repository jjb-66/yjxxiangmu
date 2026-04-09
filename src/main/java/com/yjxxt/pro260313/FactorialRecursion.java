package com.yjxxt.pro260313;

/**
 * @author harry
 * @data 2026/3/13
 * @description
 */
public class FactorialRecursion {
    public static int factorial(int n){
        System.out.println("调用 factorial("+n+")");

        if (n==1){
            System.out.println("到达出口，返回 1");
            return 1;
        }
        int result = n * factorial(n-1);
        System.out.println("factorial("+ n +")返回 " + result);
        return result;
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(n + "!=" + factorial(n));
    }
}
