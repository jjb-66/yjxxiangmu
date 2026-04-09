package com.yjxxt.pro260331;

import java.io.*;
/**
 * @author harry
 * @data 2026/3/31
 * @description
 */
class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
public class UIDTest {
    public static void main(String[] args) {
        serialize();
        deserialize();
    }
    public static void serialize() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("user.ser"))) {
            oos.writeObject(new User("张三", 20));
            System.out.println("序列化完成");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void deserialize() {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("user.ser"))) {
            User user = (User) ois.readObject();
            System.out.println("反序列化：" + user);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
//    }
//    class User {
//        private static final long serialVersionUID = 1L;
//        private String name;
//        private int age;
//        private String email;
//        public User(String name, int age) {
//            this.name = name;
//            this.age = age;
//        }
    }
}
