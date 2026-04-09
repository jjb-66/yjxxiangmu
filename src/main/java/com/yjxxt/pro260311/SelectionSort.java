package com.yjxxt.pro260311;

/**
 * @author harry
 * @data 2026/3/14
 * @description
 */
public class SelectionSort {
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            // 假设当前i是最⼩值的下标
            int minIndex = i;
            // 在i+1到末尾找更⼩的
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // 如果最⼩值的下标不是i，交换
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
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
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.print("原始数组：");
        printArray(arr);
        selectionSort(arr);
    }
}
