package com.yjxxt.pro260331;

import java.io.*;
/**
 * @author harry
 * @data 2026/3/31
 * @description
 */
class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private transient int age;
    private String school;
    public Student(int id, String name, int age, String school) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.school = school;
    }
    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', age=" + age +
                ", school='" + school + "'}";
    }
}
public class SerializeDemo {
    public static void main(String[] args) {
        String file = "student.ser";

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(file))) {
            Student stu = new Student(1001, "张三", 20, "清华大学");
            System.out.println("序列化前：" + stu);
            oos.writeObject(stu);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            Student stu = (Student) ois.readObject();
            System.out.println("反序列化后：" + stu);
            System.out.println("注意：age是transient，没有序列化");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
