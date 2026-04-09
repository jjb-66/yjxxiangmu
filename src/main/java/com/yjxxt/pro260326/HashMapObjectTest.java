package com.yjxxt.pro260326;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @author harry
 * @data 2026/3/26
 * @description
 */
class Student {
    private int id;
    private String name;
    private int score;
    public Student(int id, String name, int score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', score=" + score + "}";
    }
    // getter
    public int getId() { return id; }
    public String getName() { return name; }
    public int getScore() { return score; }
}
public class HashMapObjectTest {
    public static void main(String[] args) {
        Map<Student, String> map = new HashMap<>();
        Student s1 = new Student(1001, "张三", 85);
        Student s2 = new Student(1002, "李四", 92);
        Student s3 = new Student(1001, "张三", 85);
        map.put(s1, "优秀");
        map.put(s2, "良好");
        map.put(s3, "优秀+");
        System.out.println("map大小：" + map.size());

        map.forEach((stu, desc) -> {
            System.out.println(stu + " -> " + desc);
        });

        Student query = new Student(1001, "张三", 85);
        System.out.println("查询结果：" + map.get(query));

        Map<String, Integer> scoreCount = new HashMap<>();
        scoreCount.put("优秀", map.size());

        int sum = 0;
        for (Student stu : map.keySet()) {
            sum += stu.getScore();
        }
        System.out.println("平均分：" + (sum / map.size()));
    }
}
