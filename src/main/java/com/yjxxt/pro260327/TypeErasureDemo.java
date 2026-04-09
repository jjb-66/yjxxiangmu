package com.yjxxt.pro260327;

import java.util.ArrayList;
import java.util.List;

/**
 * @author harry
 * @data 2026/3/27
 * @description
 */
public class TypeErasureDemo {
    public static void main(String[] args) {
        List<String> stringList = new ArrayList<>();
        List<Integer> intList = new ArrayList<>();

        System.out.println("stringList class: " + stringList.getClass());
        System.out.println("intList class: " + intList.getClass());
        System.out.println("是否相同：" + (stringList.getClass() == intList.getClass()));

        System.out.println("\n=== 通过反射获取泛型类型 ===");
        try {
            java.lang.reflect.Field field = TypeErasureDemo.class.getDeclaredField("stringList");
            java.lang.reflect.ParameterizedType type =
                    (java.lang.reflect.ParameterizedType) field.getGenericType();
            System.out.println("泛型类型：" + type.getActualTypeArguments()
                    [0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private List<String> stringList = new ArrayList<>();
}
