package com.yjxxt.pro260319.p1;

/**
 * @author harry
 * @data 2026/3/19
 * @description
 */
public class SamePackage {
    public void test() {
        Parent p = new Parent();
        System.out.println("=== 同包不同类测试 ===");
        System.out.println(p.defaultField);
        System.out.println(p.protectedField);
        System.out.println(p.publicField);
        // p.privateMethod();
        p.defaultMethod();
        p.protectedMethod();
        p.publicMethod();
    }
}
