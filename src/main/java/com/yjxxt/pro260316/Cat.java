package com.yjxxt.pro260316;

/**
 * @author harry
 * @data 2026/3/16
 * @description
 */
public class Cat {
    private String name;
    private int age;
    private String color;
    public Cat(){
        System.out.println("无参构造方法");
    }
    public Cat(String name,int age,String color){
        System.out.println("有参构造方法");
        this.name = name;
        this.age = age;
        this.color = color;
    }
    public void shout(){
        System.out.println(name + "喵喵喵");
    }
    public void eat(){
        System.out.println(name + "吃东西");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", color='" + color + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Cat cat1 = new Cat();
        cat1.setName("加菲");
        cat1.setAge(2);
        cat1.setColor("白色");

        Cat cat2 = new Cat("汤姆",2,"白色");
        System.out.println(cat1);
        System.out.println(cat2);
        cat1.shout();
        cat2.eat();
    }
}
