package com.yjxxt.pro260402;

import java.lang.reflect.Method;

/**
 * @author harry
 * @data 2026/4/2
 * @description
 */
class Calculator {
    private int a;
    private int b;
    public Calculator(int a, int b) {
        this.a = a;
        this.b = b;
    }
    public int add() {
        return a + b;
    }
    private int multiply() {
        return a * b;
    }
    public static void staticMethod() {
        System.out.println("静态方法被调用");
    }
}
public class ReflectMethodDemo {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Calculator.class;
        Object obj = clazz.getConstructor(int.class, int.class).newInstance(10, 20);

        Method addMethod = clazz.getMethod("add");
        Object result = addMethod.invoke(obj);
        System.out.println("add结果：" + result);

        Method multiplyMethod = clazz.getDeclaredMethod("multiply");
        multiplyMethod.setAccessible(true);
        result = multiplyMethod.invoke(obj);
        System.out.println("multiply结果：" + result);

        Method staticMethod = clazz.getMethod("staticMethod");
        staticMethod.invoke(null);
        System.out.println("\n所有public方法：");
        Method[] methods = clazz.getMethods();
        for (Method m : methods) {
            System.out.println(" " + m.getName());
        }
    }
}
