package com.yjxxt.pro260402;

import java.lang.reflect.Constructor;

/**
 * @author harry
 * @data 2026/4/2
 * @description
 */
class Person{
    private String name;
    private int age;

    public Person() {
        System.out.println("无参构造方法");
    }
    public Person(String name) {
        this.name = name;
        System.out.println("有参构造(String)");
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("有参构造(String,int)");
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
public class ReflectConstructorDemo {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Person.class;

        Person p1 = (Person) clazz.newInstance();
        System.out.println(p1);

        Constructor<?> constructor = clazz.getConstructor(String.class);
        Person p2 = (Person) constructor.newInstance("张三");
        System.out.println(p2);

        Constructor<?> privateConstructor = clazz.getDeclaredConstructor(String.class, int.class);
        privateConstructor.setAccessible(true);
        Person p3 = (Person) privateConstructor.newInstance("李四", 20);
        System.out.println(p3);
    }
}
