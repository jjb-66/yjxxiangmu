package com.yjxxt.pro260402;

/**
 * @author harry
 * @data 2026/4/2
 * @description
 */
public class GetClassDemo {
    public static void main(String[] args) throws ClassNotFoundException {

        Class<String> clazz1 = String.class;
        System.out.println("方式1：" + clazz1.getName());

        String str = "hello";
        Class<?> clazz2 = str.getClass();
        System.out.println("方式2：" + clazz2.getName());
        System.out.println("clazz1 == clazz2：" + (clazz1 == clazz2));

        Class<?> clazz3 = Class.forName("java.lang.String");
        System.out.println("方式3：" + clazz3.getName());

        Class<Integer> intClass = int.class;
        Class<Integer> integerClass = Integer.class;
        Class<Integer> integerType = Integer.TYPE;
        System.out.println("int.class: " + intClass);
        System.out.println("Integer.class: " + integerClass);
        System.out.println("Integer.TYPE: " + integerType);
    }
}
