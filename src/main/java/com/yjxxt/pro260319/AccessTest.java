package com.yjxxt.pro260319;

import com.yjxxt.pro260319.p1.Parent;
import com.yjxxt.pro260319.p1.SamePackage;
import com.yjxxt.pro260319.p2.OtherPackageSub;

/**
 * @author harry
 * @data 2026/3/19
 * @description
 */
public class AccessTest {
    public static void main(String[] args) {
        System.out.println("===== 父类自己测试 =====");
        new Parent().testSameClass();
        System.out.println("\n===== 同包其他类测试 =====");
        new SamePackage().test();
        System.out.println("\n===== 不同包子类测试 =====");
        OtherPackageSub sub = new OtherPackageSub();
        sub.test();
        sub.testByObject();
    }
}
