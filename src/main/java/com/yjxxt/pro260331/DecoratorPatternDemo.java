package com.yjxxt.pro260331;

/**
 * @author harry
 * @data 2026/3/31
 * @description
 */
interface Coffee {
    String getDescription();
    double getCost();
}

class SimpleCoffee implements Coffee {
    @Override
    public String getDescription() {
        return "咖啡";
    }
    @Override
    public double getCost() {
        return 10.0;
    }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
    @Override
    public String getDescription() {
        return coffee.getDescription();
    }
    @Override
    public double getCost() {
        return coffee.getCost();
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }
    @Override
    public String getDescription() {
        return coffee.getDescription() + " + 牛奶";
    }
    @Override
    public double getCost() {
        return coffee.getCost() + 3.0;
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }
    @Override
    public String getDescription() {
        return coffee.getDescription() + " + 糖";
    }
    @Override
    public double getCost() {
        return coffee.getCost() + 1.0;
    }
}

class CreamDecorator extends CoffeeDecorator {
    public CreamDecorator(Coffee coffee) {
        super(coffee);
    }
    @Override
    public String getDescription() {
        return coffee.getDescription() + " + 奶油";
    }
    @Override
    public double getCost() {
        return coffee.getCost() + 5.0;
    }
}
public class DecoratorPatternDemo {
    public static void main(String[] args) {

        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + "：" + coffee.getCost() + "元");

        Coffee milkCoffee = new MilkDecorator(coffee);
        System.out.println(milkCoffee.getDescription() + "：" + milkCoffee.getCost() + "元");

        Coffee milkSugarCoffee = new SugarDecorator(new MilkDecorator(coffee));
        System.out.println(milkSugarCoffee.getDescription() + "：" + milkSugarCoffee.getCost() + "元");

        Coffee fullCoffee = new CreamDecorator(new SugarDecorator(new MilkDecorator(coffee)));
        System.out.println(fullCoffee.getDescription() + "：" + fullCoffee.getCost() + "元");
    }
}