package com.yjxxt.pro260320;

/**
 * @author harry
 * @data 2026/3/20
 * @description
 */
class NoPolymorphism {
    public void feedDog(Dog d) { d.eat(); }
    public void feedCat(Cat c) { c.eat(); }
    public void feedBird(Bird b) { b.eat(); } // 每增加⼀种动物，就要加⼀个方法
}
// 使用多态：⼀个方法搞定
class WithPolymorphism {
    public void feed(Animal a) {
        a.eat(); // 不管什么动物，都能喂
    }
}
// 新加动物类
class Bird extends Animal {
    public Bird(String name) { super(name); }
    @Override
    public void eat() { System.out.println(getName() + "在吃虫子"); }
}
public class PolymorphismBenefit {
    public static void main(String[] args) {
        WithPolymorphism feeder = new WithPolymorphism();
        // 添加新动物不用修改代码
        feeder.feed(new Dog("旺财"));
        feeder.feed(new Cat("咪咪"));
        feeder.feed(new Bird("小鸟")); // 新加的也能处理
    }
}
