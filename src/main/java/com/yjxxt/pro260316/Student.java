package com.yjxxt.pro260316;

/**
 * @author harry
 * @data 2026/3/16
 * @description
 */
public class Student {
    private int id;
    private String name;
    private int age;
    private String className;
    public Student(){
        this(0,"未知",0,"未分班");
        System.out.println("无参构造结束");
    }
    public Student(int id, String name){
        this(id,name,0,"未分班");
        System.out.println("两个参数构造结束");
    }
    public Student(int id, String name, int age, String className){
        System.out.println("全参构造开始");
        this.id = id;
        this.name = name;
        this.age = age;
        this.className = className;
        System.out.println("全参构造结束");
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", className='" + className + '\'' +
                '}';
    }

    public static void main(String[] args) {
        System.out.println("==创建无参对象==");
        Student s1 = new Student();
        System.out.println(s1);

        System.out.println("\n==创建两个参数对象==");
        Student s2 = new Student(1001, "张三");
        System.out.println(s2);

        System.out.println("\n==创建全参数对象==");
        Student s3 = new Student(1002,"李四",21,"大数据1班");
        System.out.println(s3);
    }
}
