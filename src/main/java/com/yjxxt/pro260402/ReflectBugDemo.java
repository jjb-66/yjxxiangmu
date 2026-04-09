package com.yjxxt.pro260402;

/**
 * @author harry
 * @data 2026/4/2
 * @description
 */
import java.lang.reflect.Field;
import java.lang.reflect.Method;

// 定义测试用的学生类
class Student {
    // 私有字段
    private String name;
    // 公有字段
    public int age;
    // 私有方法
    private void privateMethod() {
        System.out.println("私有方法执行");
    }
    // 公有带参方法
    public void setName(String name) {
        this.name = name;
    }
    // 公有无参方法
    public void publicMethod() {
        System.out.println("公有方法执行");
    }
}

public class ReflectBugDemo {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Student.class;

        // ========== 场景1：触发 NoSuchMethodException ==========
        // 错误1：调用不存在的方法
        try {
            Method m1 = clazz.getMethod("notExistMethod"); // 方法名不存在
            m1.invoke(clazz.newInstance());
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }

        // 错误2：用getMethod获取私有方法（权限不匹配）
        try {
            Method m2 = clazz.getMethod("privateMethod"); // private方法无法被getMethod获取
            m2.invoke(clazz.newInstance());
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }

        // 错误3：方法参数类型不匹配
        try {
            // setName需要String参数，却传int.class，参数类型不匹配
            Method m3 = clazz.getMethod("setName", int.class);
            m3.invoke(clazz.newInstance(), "张三");
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }

        try {
            Field f1 = clazz.getField("notExistField"); // 字段名不存在
            System.out.println(f1.getName());
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }

        // 错误2：用getField获取私有字段（权限不匹配）
        try {
            Field f2 = clazz.getField("name"); // private字段无法被getField获取
            System.out.println(f2.getName());
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
    }
}