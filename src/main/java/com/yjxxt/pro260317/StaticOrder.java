package com.yjxxt.pro260317;

/**
 * @author harry
 * @data 2026/3/17
 * @description
 */
public class StaticOrder {
    public static int a = 10;
    public static int b;
    static {
        System.out.println("静态代码块1执⾏");
        b = a * 2;
    }
    public int x = 5;
    {
        System.out.println("成员代码块执⾏，x=" + x);
        x = 10;
    }

    public static int c = 30;

    static {
        System.out.println("静态代码块2执⾏，c=" + c);
    }

    public StaticOrder() {
        System.out.println("构造⽅法执⾏，x=" + x);
    }
    public static void main(String[] args) {
        System.out.println("main⽅法开始");
        System.out.println("a=" + a + ", b=" + b + ", c=" + c);
        System.out.println("\n创建第⼀个对象：");
        StaticOrder obj1 = new StaticOrder();
        System.out.println("\n创建第⼆个对象：");
        StaticOrder obj2 = new StaticOrder();
    }
}
