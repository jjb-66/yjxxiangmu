package com.yjxxt.pro260327;
/**
 * @author harry
 * @data 2026/3/27
 * @description
 */
public class Box<T> {
    private T item;

    public void set(T item){
        this.item = item;
    }
    public T get(){
        return item;
    }
    public <U> void printInfo(U info){
        System.out.println("item:" + item + ",  info:" + info);
    }

    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.set("Hello");
        String s = stringBox.get();
        System.out.println("String:" + s);

        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        int n = intBox.get();
        System.out.println("Integer:" + n);

        Box<Student> studentBox = new Box<>();
        studentBox.set(new Student(1, "张三",85));
        Student stu = studentBox.get();
        System.out.println("Student:" + stu);

        stringBox.printInfo("额外信息");
        stringBox.printInfo(123);
    }
}
class Student{
    private int id;
    private String name;
    private int score;
    public Student(int id, String name, int score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", score=" + score +
                '}';
    }
}