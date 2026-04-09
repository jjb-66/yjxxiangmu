package com.yjxxt.pro260311;

/**
 * @author harry
 * @data 2026/3/14
 * @description
 */
public class aa {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        for (int i = 0; i <= arr.length; i++) { // <= 导致越界
            System.out.println(arr[i]);
        }
    }
}
