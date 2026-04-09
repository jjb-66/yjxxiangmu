package com.yjxxt.pro260310;

/**
 * @author harry
 * @data 2026/3/14
 * @description
 */
public class Bug {
    public static void main(String[] args) {
        // 场景1：条件永远为真
        for (int i = 0; i >= 0; i++) {
            System.out.println(i); // 永远不会停
        }
// 场景2：忘记增量
        int i = 0;
        while (i < 10) {
            System.out.println(i);
// 忘记 i++
        }
    }
}
