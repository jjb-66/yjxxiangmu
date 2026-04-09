package com.yjxxt.pro260402;

import java.lang.reflect.Field;

/**
 * @author harry
 * @data 2026/4/2
 * @description
 */
class User {
    private String username;
    private String password;
    public int age;
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
    @Override
    public String toString() {
        return "User{username='" + username + "', password='" + password +
                "', age=" + age + "}";
    }
}
public class ReflectFieldDemo {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = User.class;
        Object obj = clazz.getConstructor(String.class, String.class)
                .newInstance("admin", "123456");
        System.out.println("修改前：" + obj);

        Field ageField = clazz.getField("age");
        ageField.set(obj, 25);

        Field usernameField = clazz.getDeclaredField("username");
        usernameField.setAccessible(true);
        usernameField.set(obj, "root");
        Field passwordField = clazz.getDeclaredField("password");
        passwordField.setAccessible(true);
        passwordField.set(obj, "654321");
        System.out.println("修改后：" + obj);

        System.out.println("\n所有字段：");
        Field[] fields = clazz.getDeclaredFields();
        for (Field f : fields) {
            System.out.println(" " + f.getName() + " (类型：" + f.getType(
            ) + ")");
        }
    }
}
