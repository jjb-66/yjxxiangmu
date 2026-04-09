package com.yjxxt.pro260325;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * @author harry
 * @data 2026/3/25
 * @description
 */
public class ListPerformance {
    public static void main(String[] args) {
        int size = 100000;
        // 测试尾部插⼊
        System.out.println("=== 尾部插⼊ " + size + " 条数据 ===");
        testAddLast(new ArrayList<>(), size);
        testAddLast(new LinkedList<>(), size);
        // 测试头部插⼊
        System.out.println("\n=== 头部插⼊ 10000 条数据 ===");
        testAddFirst(new ArrayList<>(), 10000);
        testAddFirst(new LinkedList<>(), 10000);
        // 测试中间插⼊
        System.out.println("\n=== 中间插⼊ 10000 条数据 ===");
        testAddMiddle(new ArrayList<>(), 10000);
        testAddMiddle(new LinkedList<>(), 10000);
        // 测试查询
        System.out.println("\n=== 随机查询 10000 次 ===");
        testGet(new ArrayList<>(), 10000);
        testGet(new LinkedList<>(), 10000);
    }
    public static void testAddLast(List<Integer> list, int count) {
        long start = System.currentTimeMillis();
        for (int i = 0; i < count; i++) {
            list.add(i); // 尾部添加
        }
        long end = System.currentTimeMillis();
        System.out.println(list.getClass().getSimpleName() + " 尾部插⼊耗时：" + (end - start) + "ms");
    }
    public static void testAddFirst(List<Integer> list, int count) {
        long start = System.currentTimeMillis();
        for (int i = 0; i < count; i++) {
            list.add(0, i); // 头部添加
        }
        long end = System.currentTimeMillis();
        System.out.println(list.getClass().getSimpleName() + " 头部插⼊耗时：" + (end - start) + "ms");
    }
    public static void testAddMiddle(List<Integer> list, int count) {
        // 先填充⼀些数据
        for (int i = 0; i < count * 2; i++) {
            list.add(i);
        }
        long start = System.currentTimeMillis();
        for (int i = 0; i < count; i++) {
            list.add(list.size() / 2, i); // 中间插⼊
        }
        long end = System.currentTimeMillis();
        System.out.println(list.getClass().getSimpleName() + " 中间插⼊耗时：" + (end - start) + "ms");
    }
    public static void testGet(List<Integer> list, int count) {
        // 先填充数据
        for (int i = 0; i < count * 10; i++) {
            list.add(i);
        }
        long start = System.currentTimeMillis();
        for (int i = 0; i < count; i++) {
            int index = (int) (Math.random() * list.size());
            list.get(index); // 随机查询
        }
        long end = System.currentTimeMillis();
        System.out.println(list.getClass().getSimpleName() + " 随机查询耗时：" + (end - start) + "ms");
    }

}
