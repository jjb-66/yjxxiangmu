package com.yjxxt.pro260317;

/**
 * @author harry
 * @data 2026/3/17
 * @description
 */
public class ArrayUtils {
    private ArrayUtils() {}

    public static int max(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int min(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("数组不能为空");
        }
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int sum(int[] arr) {
        if (arr == null) return 0;
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    public static double average(int[] arr) {
        if (arr == null || arr.length == 0) return 0;
        return (double) sum(arr) / arr.length;
    }

    public static void print(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public static void main(String[] args) {
        int[] arr = {34, 67, 12, 89, 45};
        System.out.print("数组：");
        ArrayUtils.print(arr);
        System.out.println("最⼤值：" + ArrayUtils.max(arr));
        System.out.println("最⼩值：" + ArrayUtils.min(arr));
        System.out.println("总和：" + ArrayUtils.sum(arr));
        System.out.println("平均值：" + ArrayUtils.average(arr));
    }
}
