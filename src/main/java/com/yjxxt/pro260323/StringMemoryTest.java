package com.yjxxt.pro260323;

/**
 * @author harry
 * @data 2026/3/23
 * @description
 */
public class StringMemoryTest {
    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "hello";
        System.out.println("s1 == s2: " + (s1 == s2)); // true
        String s3 = new String("hello");
        String s4 = new String("hello");
        System.out.println("s3 == s4: " + (s3 == s4)); // false
        System.out.println("s1 == s3: " + (s1 == s3)); // false
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true
        String s5 = "he" + "llo";
        System.out.println("s1 == s5: " + (s1 == s5)); // true
        String s6 = "he";
        String s7 = s6 + "llo";
        System.out.println("s1 == s7: " + (s1 == s7)); // false
        String s8 = s7.intern();
        System.out.println("s1 == s8: " + (s1 == s8)); // true
    }
}
