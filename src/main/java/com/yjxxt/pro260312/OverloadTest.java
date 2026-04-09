package com.yjxxt.pro260312;

/**
 * @author harry
 * @data 2026/3/12
 * @description
 */
public class OverloadTest {
    public static int add(int a,int b){
        System.out.println("int + int");
        return a+b;
    }
    public static double add(double a,double b){
        System.out.println("double + double");
        return a+b;
    }
    public static double add(int a,double b){
        System.out.println("int + double");
        return a+b;
    }
    public static int add(int a,int b,int c){
        System.out.println("三个int");
        return a+b+c;
    }
    public static void main(String[] args) {
        System.out.println(add(1,2));
        System.out.println(add(1.0,2.0));
        System.out.println(add(1,2.0));
        System.out.println(add(1,2,3));

        System.out.println(add(1,2.0f));
    }
}
