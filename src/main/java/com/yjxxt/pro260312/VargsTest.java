package com.yjxxt.pro260312;

/**
 * @author harry
 * @data 2026/3/12
 * @description
 */
public class VargsTest {
    public static void printNames(String... names) {
        System.out.println("传入"+names.length+"个名字:");
        for (String name : names) {
            System.out.println(" " + name);
        }
    }
    public static void printInfo(String prefix, String... names){
        System.out.println(prefix);
        for (String name : names){
            System.out.println(" " + name);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        printNames("张三","李四","王五");
        String[] arr = {"赵六","钱七"};
        printNames(arr);
        printNames();
        printInfo("学生名单:", "张三", "李四", "王五");
    }
}
