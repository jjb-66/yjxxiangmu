package com.yjxxt.pro260320;

/**
 * @author harry
 * @data 2026/3/20
 * @description
 */

class PetShop {
    // 多态参数：可以接收任何Animal⼦类
    public void sell(Animal a) {
        System.out.println("售出：" + a.getName());
    }
    // 多态返回值：返回Animal，实际可以是Dog或Cat
    public Animal buy(String type) {
        if ("dog".equals(type)) {
            return new Dog("新狗狗");
        } else if ("cat".equals(type)) {
            return new Cat("新猫咪");
        }
        return null;
    }
}
public class PolymorphismApp {
    public static void main(String[] args) {
        PetShop shop = new PetShop();
        // 多态参数
        shop.sell(new Dog("哈士奇"));
        shop.sell(new Cat("布偶猫"));
        // 多态返回值
        Animal a = shop.buy("dog");
        a.eat(); // 实际调⽤Dog的eat
        // 结合instanceof安全使⽤
        Animal pet = shop.buy("cat");
        if (pet instanceof Cat) {
            Cat cat = (Cat) pet;
            cat.catchMouse();
        }
    }
}
