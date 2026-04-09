package com.yjxxt.pro260323;

/**
 * @author harry
 * @data 2026/3/23
 * @description
 */
public class StringMethods {
    public static void main(String[] args) {
        String str = " Hello, Java Programming ";
        System.out.println("原字符串：'" + str + "'");
        System.out.println("长度：" + str.length());
        System.out.println("trim后：'" + str.trim() + "'");
        System.out.println("转大写：" + str.toUpperCase());
        System.out.println("转小写：" + str.toLowerCase());
        // 判断
        System.out.println("是否以Hello开头：" + str.trim().startsWith("Hello"));
        System.out.println("是否包含Java：" + str.contains("Java"));
        System.out.println("是否为空：" + str.isEmpty());
        // 查找
        System.out.println("'Java'的位置：" + str.indexOf("Java"));
        System.out.println("最后一个'a'的位置：" + str.lastIndexOf('a'));
        // 截取
        String sub = str.substring(str.indexOf("Java"), str.indexOf("Programming")).trim();
        System.out.println("截取Java部分：'" + sub + "'");
        // 分割
        String[] words = str.trim().split("[, ]+"); // 逗号和空格分割
        System.out.println("单词分割：");
        for (String word : words) {
            System.out.println(" " + word);
        }
        // 替换
        System.out.println("替换Java为Python：" + str.replace("Java", "Python"));
        System.out.println("替换所有空格为-：" + str.replaceAll("\\s+", "-"));
    }
}
