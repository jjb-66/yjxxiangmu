package com.yjxxt.pro260320;

/**
 * @author harry
 * @data 2026/3/20
 * @description
 */


class Animal {
    private String name;
    public Animal(String name) {
        this.name = name;
    }
    public void eat() {
        System.out.println(name + "在吃东西");
    }
    public void sleep() {
        System.out.println(name + "在睡觉");
    }
    public String getName() {
        return name;
    }
}
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    @Override
    public void eat() {
        System.out.println(getName() + "在啃骨头");
    }
    public void watchDoor() {
        System.out.println(getName() + "在看门");
    }
}
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
    @Override
    public void eat() {
        System.out.println(getName() + "在吃鱼");
    }
    public void catchMouse() {
        System.out.println(getName() + "在抓老鼠");
    }
}
public class PolymorphismTest {
    public static void main(String[] args) {
        Animal a1 = new Dog("旺财");
        Animal a2 = new Cat("咪咪");
        a1.eat();
        a2.eat();
        a1.sleep();
        Animal a = new Dog("来福");
        Cat c = (Cat) a;

        if (a1 instanceof Dog) {
            Dog d = (Dog) a1;
            d.watchDoor();
        }

        feed(a1);
        feed(a2);
    }

    public static void feed(Animal a) {
        System.out.print("喂食：");
        a.eat();
    }
}
