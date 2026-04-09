package com.yjxxt.pro260318;

/**
 * @author harry
 * @data 2026/3/18
 * @description
 */
class Animal {
    private String type;

    static {
        System.out.println("Animal静态代码块");
    }
    {
        System.out.println("Animal普通代码块,type = " + type);
    }
    public Animal() {
        System.out.println("Animal无参构造开始");
        this.type = "动物";
        System.out.println("Animal无参构造结束");
    }
    public Animal(String type) {
        System.out.println("Animal有参构造开始");
        this.type = type;
        System.out.println("Animal有参构造结束");
    }
    public void eat() {
        System.out.println("Animal吃吃吃");
    }
}
class Dog extends Animal {
    private String name;
    static {
        System.out.println("Dog静态代码块");
    }

    {
        System.out.println("Dog普通代码块,name = " + name);
    }
    public Dog() {
        // 默认调⽤super()
        System.out.println("Dog无参构造开始");
        this.name = "无名";
        System.out.println("Dog无参构造结束");
    }
    public Dog(String name) {
        super("犬科"); // 调⽤⽗类有参构造
        System.out.println("Dog有参构造开始");
        this.name = name;
        System.out.println("Dog有参构造结束");
    }
    @Override
    public void eat() {
        System.out.println(name + "在吃骨头");
    }
}
public class ExtendsOrderTest {
    public static void main(String[] args) {
        System.out.println("=== 第⼀次创建Dog对象 ===");
        Dog dog1 = new Dog();
        System.out.println("\n=== 第⼆次创建Dog对象 ===");
        Dog dog2 = new Dog("旺财");
    }
}
