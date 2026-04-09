package com.yjxxt.pro260318;

/**
 * @author harry
 * @data 2026/3/18
 * @description
 */
class Parent {
    public Number getValue() throws Exception {
        System.out.println("父类方法");
        return 10;
    }
    public void show() {
        System.out.println("父类show");
    }
}
class Child extends Parent {
    @Override
    public Integer getValue() throws RuntimeException {
        System.out.println("子类重写⽅法");
        return 20;
    }
    @Override
    public void show() {
        System.out.println("子类重写show");
        super.show();
    }
}
public class OverrideRuleTest {
    public static void main(String[] args) {
        Parent p = new Child();
        try {
            Number n = p.getValue();
            System.out.println("获取值：" + n);
        } catch (Exception e) {
            e.printStackTrace();
        }
        p.show();
    }
}
