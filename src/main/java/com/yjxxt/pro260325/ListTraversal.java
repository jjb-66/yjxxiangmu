package com.yjxxt.pro260325;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * @author harry
 * @data 2026/3/25
 * @description
 */
public class ListTraversal {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("java");
        list.add("python");
        list.add("c++");
        list.add("javaScript");
        for (String s : list) {System.out.println(s);
            if ("java".equals(s)) {
                list.remove(s); // 抛异常
            }

        }

        System.out.println("=== 方式1：普通for循环（带下标）===");
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            System.out.println(i + ": " + s);
        }
        System.out.println("\n=== 方式2：增强for循环 ===");
        for (String s : list) {
            System.out.println(s);
        }
        System.out.println("\n=== 方式3：Iterator迭代器 ===");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String s = it.next();
            System.out.println(s);
        }
        System.out.println("\n=== 方式4：forEach方法（JDK8）===");
        list.forEach(System.out::println);
    }
}
