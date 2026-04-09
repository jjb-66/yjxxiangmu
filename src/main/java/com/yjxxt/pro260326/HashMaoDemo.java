package com.yjxxt.pro260326;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * @author harry
 * @data 2026/3/26
 * @description
 */
public class HashMaoDemo {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();

        map.put(1001, "张三");
        map.put(1002, "李四");
        map.put(1003, "王五");
        map.put(1001, "张三丰");
        System.out.println("map:" + map);

        String name = map.get(1002);
        System.out.println("1002对应的值" + name);
        System.out.println("不存在的key:" + map.get(9999));

        System.out.println("是否包含key 1001:" + map.containsKey(1001));
        System.out.println("是否包含value 李四:" + map.containsValue("李四"));

        System.out.println("是否为空：" + map.isEmpty());
        System.out.println("大小：" + map.size());

        map.remove(1003);
        System.out.println("删除后：" + map);

        System.out.println("\n=== 遍历keySet ===");
        Set<Integer> keys = map.keySet();
        for (Integer key : keys) {
            System.out.println(key + "->" + map.get(key));
        }

        System.out.println("\n=== 遍历entrySet ===");
        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for (Map.Entry<Integer, String> entry : entries) {
            System.out.println(entry.getKey() + "->" + entry.getValue());
        }

        System.out.println("\n=== forEach遍历 ===");
        map.forEach((key, value) -> System.out.println(key + "->" + value));

        System.out.println("\n=== JDK8新增 ===");
        map.putIfAbsent(1004, "赵六");
        map.computeIfAbsent(1005, k -> "钱七");
        map.merge(1001,"新值",(oldVal, newVal)-> oldVal + "&" + newVal);

        System.out.println(map);

    }
}
