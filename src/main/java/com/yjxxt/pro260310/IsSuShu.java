package com.yjxxt.pro260310;

/**
 * @author harry
 * @data 2026/3/14
 * @description
 */
public class IsSuShu {
    public static void main(String[] args) {

// 找出1-100之间的素数
        for (int i = 2; i <= 100; i++) {
            boolean isPrime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break; // 找到因数就跳出内层循环
                }
            }
            if (isPrime) {
                System.out.print(i + " ");
            }
        }
    }
}
