package com.yjxxt.pro260320;

/**
 * @author harry
 * @data 2026/3/20
 * @description
 */
public class PolymorphismArray {
    public static void main(String[] args) {
        // 创建多态数组
        Animal[] animals = new Animal[4];
        animals[0] = new Dog("旺财");
        animals[1] = new Cat("咪咪");
        animals[2] = new Dog("来福");
        animals[3] = new Cat("花花");
        // 统⼀处理
        for (Animal a : animals) {
            System.out.println("=== " + a.getName() + " ===");
            a.eat();
            a.sleep();
            // 根据实际类型调用特有方法
            if (a instanceof Dog) {
                ((Dog) a).watchDoor();
            } else if (a instanceof Cat) {
                ((Cat) a).catchMouse();
            }
            System.out.println();
        }
    }
}
