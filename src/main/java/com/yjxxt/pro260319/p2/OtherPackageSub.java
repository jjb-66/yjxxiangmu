package com.yjxxt.pro260319.p2;

import com.yjxxt.pro260319.p1.Parent;

/**
 * @author harry
 * @data 2026/3/19
 * @description
 */

public class OtherPackageSub extends Parent {
    public void test() {
        System.out.println("=== 不同包子类测试 ===");
        // System.out.println(privateField); // ✗
        // System.out.println(defaultField); // ✗ 不同包不可见
        System.out.println(protectedField); // ✓ 通过继承
        System.out.println(publicField); // ✓
        // privateMethod(); // ✗
        // defaultMethod(); // ✗
        protectedMethod(); // ✓
        publicMethod(); // ✓
    }
    public void testByObject() {
        Parent p = new Parent();
        System.out.println("=== 不同包子类通过对象访问 ===");
        // System.out.println(p.privateField); // ✗
        // System.out.println(p.defaultField); // ✗
        // System.out.println(p.protectedField); // ✗ 通过对象不行，需通过继承
        System.out.println(p.publicField); // ✓
        // p.privateMethod(); // ✗
        // p.defaultMethod(); // ✗
        // p.protectedMethod(); // ✗ 通过对象不行
        p.publicMethod(); // ✓
    }
}
