package com.yjxxt.pro260311;

/**
 * @author harry
 * @data 2026/3/14
 * @description
 */
public class BubbleSort {
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        // 外层循环：需要⽐较n-1轮
        for (int i = 0; i < n - 1; i++) {
            // 内层循环：每轮⽐较相邻元素
            // n-1-i：每轮确定⼀个最⼤值放在末尾，所以⽐较次数减少
            for (int j = 0; j < n - 1 - i; j++) {
                // 如果前⼀个⽐后⼀个⼤，交换
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            // 打印每轮结果
            System.out.print("第" + (i+1) + "轮：");
            printArray(arr);
        }
    }
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {87, 45, 14, 23, 34, 90, 67};
        System.out.print("原始数组：");
        printArray(arr);
        bubbleSort(arr);
    }
}
