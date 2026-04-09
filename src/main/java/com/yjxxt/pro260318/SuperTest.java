package com.yjxxt.pro260318;

/**
 * @author harry
 * @data 2026/3/18
 * @description
 */



class Person {
    protected String name;
    protected int age;
    public Person() {
        System.out.println("Person构造");
    }
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person有参构造");
    }
    public void showInfo() {
        System.out.println("姓名：" + name + "，年龄：" + age);
    }
}
class Student extends Person {
    private String school;
    private int score;
    public Student(String name, int age, String school, int score) {
        super(name, age);
        this.school = school;
        this.score = score;
        System.out.println("Student有参构造");
    }
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("学校：" + school + "，成绩：" + score);
    }

    public void testSuper() {
        System.out.println("⽗类name：" + super.name);
        System.out.println("本类name：" + this.name);
    }
}
public class SuperTest {
    public static void main(String[] args) {
        Student s = new Student("张三", 18, "清华大学", 90);
        s.showInfo();
        s.testSuper();
    }
}
