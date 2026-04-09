package com.yjxxt.pro260331;

import java.io.*;
/**
 * @author harry
 * @data 2026/3/31
 * @description
 */
class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private Address address;
    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public Person deepCopy() {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(this);

            ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
            ObjectInputStream ois = new ObjectInputStream(bais);
            return (Person) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
    public void setName(String name) { this.name = name; }
    public Address getAddress() { return address; }
    @Override
    public String toString() {
        return "Person{name='" + name + "', address=" + address + "}";
    }
}
class Address implements Serializable {
    private static final long serialVersionUID = 1L;
    private String city;
    private String street;
    public Address(String city, String street) {
        this.city = city;
        this.street = street;
    }
    public void setCity(String city) { this.city = city; }
    @Override
    public String toString() {
        return "Address{city='" + city + "', street='" + street + "'}";
    }
}
public class DeepCopyDemo {
    public static void main(String[] args) {
        Address addr = new Address("北京", "长安街");
        Person p1 = new Person("张三", addr);

        Person p2 = p1.deepCopy();
        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);
        System.out.println("p1 == p2: " + (p1 == p2));
        System.out.println("p1.address == p2.address: " + (p1.getAddress() == p2.getAddress()));

        p1.getAddress().setCity("上海");
        System.out.println("\n修改后：");
        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);
    }
}