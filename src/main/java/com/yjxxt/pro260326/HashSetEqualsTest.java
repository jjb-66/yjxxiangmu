package com.yjxxt.pro260326;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * @author harry
 * @data 2026/3/26
 * @description
 */
class Person{
    private int id;
    private String name;
    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id,name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return id == person.id &&
                Objects.equals(name, person.name);
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
public class HashSetEqualsTest {
    public static void main(String[] args) {
        Set<Person> set = new HashSet<>();
        Person p1 = new Person(1, "张三");
        Person p2 = new Person(1, "张三");

        set.add(p1);
        set.add(p2);

        System.out.println("p1.hashCode:" + p1.hashCode());
        System.out.println("p2.hashCode:" + p2.hashCode());
        System.out.println("集合大小:" + set.size());

        System.out.println("是否包含p1：" + set.contains(p1));
        System.out.println("是否包含新对象：" + set.contains(new Person(1, "张三")));

        System.out.println("\n=== 取消注释Person中的hashCode和equals再测试 ===");
    }
}
