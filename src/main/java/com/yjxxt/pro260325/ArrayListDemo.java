package com.yjxxt.pro260325;

import java.util.ArrayList;
import java.util.List;

/**
 * @author harry
 * @data 2026/3/25
 * @description
 */
public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("李四");
        list.add("王五");
        list.add(1, "赵六");
        System.out.println("添加后：" + list);

        String name = list.get(2);
        System.out.println("下标2的元素：" + name);

        list.set(0, "张三丰");
        System.out.println("修改后：" + list);

        list.remove(1);
        list.remove("王五");
        System.out.println("删除后：" + list);

        System.out.println("是否包含张三丰：" + list.contains("张三丰"));
        System.out.println("是否为空：" + list.isEmpty());
        System.out.println("大小：" + list.size());

        System.out.println("张三丰的位置：" + list.indexOf("张三丰"));

        list.clear();
        System.out.println("清空后：" + list);
    }
}
