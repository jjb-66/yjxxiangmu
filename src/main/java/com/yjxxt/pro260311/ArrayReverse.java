package com.yjxxt.pro260311;

/**
 * @author harry
 * @data 2026/3/14
 * @description
 */
public class ArrayReverse {
    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            // 交换左右元素
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        System.out.print("反转前：");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        reverse(arr);
        System.out.print("\n反转后：");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
