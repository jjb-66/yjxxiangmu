package com.yjxxt.pro260309;

/**
 * @author harry
 * @data 2026/3/14
 * @description
 */
public class StringMemoryTest {
    public static void main(String[] args) {
        String s1 = "jiang";
        String s2 = "jiang";
        String s3 = new String("jiang");
        String s4 = new String("jiang");
        System.out.println("s1 == s2: " + (s1 == s2)); // true
        System.out.println("s1 == s3: " + (s1 == s3)); // false
        System.out.println("s3 == s4: " + (s3 == s4)); // false
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true
    }
}
