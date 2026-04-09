package com.yjxxt.pro260312;

/**
 * @author harry
 * @data 2026/3/12
 * @description
 */
public class AmbiguousTest {
    public static void fun(int a, double b) {
        System.out.println("int, double");
    }
    public static void fun(double a, int b) {
        System.out.println("double, int");
    }
    public static void main(String[] args) {
//         fun(1, 1);
        // 1可以匹配int，也可以⾃动提升为double
    }
}
