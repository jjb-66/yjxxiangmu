package com.yjxxt.pro260309;

/**
 * @author harry
 * @data 2026/3/14
 * @description
 */
public class PassValueTest {
    public static void main(String[] args) {
        int num = 10;
        String str = "Hello";
        int[] arr = {1, 2, 3};
        change(num, str, arr);
        System.out.println("num: " + num); // 10（不变）
        System.out.println("str: " + str); // Hello（不变）
        System.out.println("arr[0]: " + arr[0]); // 100（变了）
    }
    static void change(int num, String str, int[] arr) {
        num = 20;
        str = "World";
        arr[0] = 100;
        String[] names = new String[3];
        System.out.println(names[0].length());
    }
}
