package com.yjxxt.pro260324;

/**
 * @author harry
 * @data 2026/3/24
 * @description
 */
public class WrapperBasic {
    public static void main(String[] args) {
        Integer i1 = new Integer(100);// 旧方式
        Integer i2 = Integer.valueOf(100);
        Integer i3 = 100;//自动装箱

        int n1 = i1.intValue();
        int n2 = i2;
        System.out.println("i1:" + i1);
        System.out.println("i2:" + i2);
        System.out.println("i3:" + i3);

        String str = "123";
        int num = Integer.parseInt(str);
        double d = Double.parseDouble("3.14");
        boolean b = Boolean.parseBoolean("true");

        System.out.println("num:" + num);
        System.out.println("d:" + d);
        System.out.println("b:" + b);

        String s1 = Integer.toString(456);
        String s2 = String.valueOf(789);
        String s3 = 100 + "";

        System.out.println("s1:" + s1);
        System.out.println("s2:" + s2);

        System.out.println("100的二进制：" + Integer.toBinaryString(100));
        System.out.println("100的八进制：" + Integer.toOctalString(100));
        System.out.println("100的十六进制：" + Integer.toHexString(100));
    }
}
