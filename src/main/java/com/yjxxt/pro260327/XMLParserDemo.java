package com.yjxxt.pro260327;

import java.util.ArrayList;
import java.util.List;

/**
 * @author harry
 * @data 2026/3/27
 * @description
 */
class Student2 {
    private int id;
    private String name;
    private int age;
    private String gender;
    private double score;
    public Student2(int id, String name, int age, String gender, double score) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.score = score;
    }
    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', age=" + age +
                ", gender='" + gender + "', score=" + score + "}";
    }
}
public class XMLParserDemo {
    public static void main(String[] args) {

        List<Student2> students = parseXML();

        System.out.println("解析到的学生信息：");
        for (Student2 stu : students) {
            System.out.println(stu);
        }

    }

    public static List<Student2> parseXML() {
        List<Student2> list = new ArrayList<>();

        list.add(new Student2(1001, "张三", 20, "男", 85.5));
        list.add(new Student2(1002, "李四", 21, "女", 92.0));
        list.add(new Student2(1003, "王五", 20, "男", 78.5));
        return list;
    }
}
