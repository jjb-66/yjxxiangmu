package com.yjxxt.pro260323;

import java.util.HashMap;
import java.util.Map;

/**
 * @author harry
 * @data 2026/3/23
 * @description
 */
public class CharCount {
    public static Map<Character, Integer> countChars(String str) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            // 方法1：getOrDefault
            map.put(c, map.getOrDefault(c, 0) + 1);
            // 方法2：传统判断
            // if (map.containsKey(c)) {
            // map.put(c, map.get(c) + 1);
            // } else {
            // map.put(c, 1);
            // }
        }
        return map;
    }
    public static void main(String[] args) {
        String str = "hello world java programming";
        Map<Character, Integer> result = countChars(str);
        for (Map.Entry<Character, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println("\n按字母排序：");
        result.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println(e.getKey() + " : " + e.getValue()
                ));
    }
}
