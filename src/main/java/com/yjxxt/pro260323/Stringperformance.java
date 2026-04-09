package com.yjxxt.pro260323;

/**
 * @author harry
 * @data 2026/3/23
 * @description
 */
public class Stringperformance {
    public static void main(String[] args) {
        int n = 100000;
        // 测试String拼接
        long start = System.currentTimeMillis();
        String s = "";
        for (int i = 0; i < n; i++) {
            s += "a"; // 每次创建新对象
        }
        long end = System.currentTimeMillis();
        System.out.println("String拼接耗时：" + (end - start) + "ms");
        // 测试StringBuilder
        start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("a"); // 同⼀个对象
        }
        end = System.currentTimeMillis();
        System.out.println("StringBuilder耗时：" + (end - start) + "ms");
        // 测试StringBuffer（线程安全）
        start = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < n; i++) {
            sbf.append("a");
        }
        end = System.currentTimeMillis();
        System.out.println("StringBuffer耗时：" + (end - start) + "ms");
    }
}
