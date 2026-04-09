package com.yjxxt.pro260319.p1;

/**
 * @author harry
 * @data 2026/3/19
 * @description
 */
public class Parent {
    private String privateField = "private";
    String defaultField = "default";
    protected String protectedField = "protected";
    public String publicField = "public";
    private void privateMethod() {
        System.out.println("private方法");
    }
    void defaultMethod() {
        System.out.println("default方法");
    }
    protected void protectedMethod() {
        System.out.println("protected方法");
    }
    public void publicMethod() {
        System.out.println("public方法");
    }
    public void testSameClass() {
        System.out.println("=== 本类中测试 ===");
        System.out.println(privateField);
        System.out.println(defaultField);
        System.out.println(protectedField);
        System.out.println(publicField);
        privateMethod();
        defaultMethod();
        protectedMethod();
        publicMethod();
    }
}
