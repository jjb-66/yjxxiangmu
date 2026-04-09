package com.yjxxt.pro260326;

import java.util.HashSet;
import java.util.Set;

/**
 * @author harry
 * @data 2026/3/26
 * @description
 */
public class HashSetDemo {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("张三");
        set.add("李四");
        set.add("王五");
        set.add("张三");
        System.out.println("集合:" + set);

        set.remove("李四");
        System.out.println("删除后:" + set);

        System.out.println("是否包含张三：" + set.contains("张三"));
        System.out.println("是否为空：" + set.isEmpty());

        System.out.println("\n=== 增强for遍历 ===");
        for (String s : set){
            System.out.println(s);
        }

        System.out.println("=== forEach遍历 ===");
        set.forEach(System.out::println);
    }
}
