package com.yjxxt.pro260317;

/**
 * @author harry
 * @data 2026/3/17
 * @description
 */
public class Employee {
    private int id;
    private String name;

    public static String companyName = "优极限大数据";

    public static int count = 0;

    public Employee(String name) {
        this.name = name;
        this.id = ++count;
    }

    public static void setCompanyName(String newName){
        companyName = newName;
    }

    public static String getCompanyName(){
        return companyName;
    }

    public static int getCount(){
        return count;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public static void main(String[] args)  {
        System.out.println("当前员⼯数：" + Employee.getCount());
        System.out.println("公司名称：" + Employee.getCompanyName());
        Employee e1 = new Employee("张三");
        Employee e2 = new Employee("李四");
        Employee e3 = new Employee("王五");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        System.out.println("当前员⼯数：" + Employee.getCount());
        System.out.println(e1.companyName);
    }
}
