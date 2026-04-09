package com.yjxxt.pro260313;

/**
 * @author harry
 * @data 2026/3/13
 * @description
 */
public class StackOverflowDemo {
    // ⽆出⼝递归
    public static void infiniteRecursion() {
        System.out.println("调⽤中...");
        infiniteRecursion(); // 永远不返回
    }
    // 出⼝条件永远达不到
    public static void badRecursion(int n) {
        if (n == 100) return; // 如果n从1开始，永远到不了100
        System.out.println(n);
        badRecursion(n - 1); // 越来越⼩，离100越来越远
    }
    public static void main(String[] args) {
        // infiniteRecursion(); // 会StackOverflow
        badRecursion(1); // 也会StackOverflow
    }
}
