package com.yjxxt.pro260324;

/**
 * @author harry
 * @data 2026/3/24
 * @description
 */
public class IntergerCacheTest {
    public static void main(String[] args) {
        Integer a1 = 127;
        Integer a2 = 127;
        System.out.println("127: a1 == a2 ?" + (a1 == a2));//true

        //超出缓存范围
        Integer b1 = 128;
        Integer b2 = 128;
        System.out.println("128: b1 == b2 ?" + (b1 == b2));//false

        Integer c1 = new Integer(127);
        Integer c2 = 127;
        System.out.println("new 127 vs 127:" + (c1 == c2));//false

        Integer d1 = Integer.valueOf(127);
        Integer d2 = Integer.valueOf(127);
        System.out.println("valueOf(127):" + (d1 == d2));

        Integer e1 = Integer.valueOf(128);
        Integer e2 = Integer.valueOf(128);
        System.out.println("valueOf(128):" + (e1 == e2));

        Long l1 = 127L;
        Long l2 = 127L;
        System.out.println("Long 127:" +(l1 == l2));

        Long l3 = 128L;
        Long l4 = 128L;
        System.out.println("Long 128:" +(l3 == l4));

        Boolean bool1 = true;
        Boolean bool2 = true;
        System.out.println("Boolean true:" + (bool1 == bool2));

    }
}
