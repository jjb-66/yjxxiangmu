package com.yjxxt.pro260326;

import java.util.HashMap;
import java.util.Map;

/**
 * @author harry
 * @data 2026/3/26
 * @description
 */
class Key {
    int id;
    String name;
    // 没重写hashCode和equals
    public Key(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class Test {
    public static void main(String[] args) {
        Map<Key, String> map = new HashMap<>();
        map.put(new Key(1, "test"), "value");
        System.out.println(map.get(new Key(1, "test"))); // null
    }
}
