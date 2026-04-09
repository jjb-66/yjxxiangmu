package com.yjxxt.pro260402;

import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/**
 * @author harry
 * @data 2026/4/2
 * @description
 */
class UserService {
    private String name;
    private int age;
    public UserService(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void sayHello() {
        System.out.println("Hello, I'm " + name + ", " + age + " years old");
    }
}
public class SimpleIOC {
    private Properties props = new Properties();
    public SimpleIOC(String configFile) throws Exception {
        // 替换原props.load代码
        props.load(new InputStreamReader(new FileInputStream(configFile), StandardCharsets.UTF_8));
    }
    public Object getBean(String beanName) throws Exception {
        String className = props.getProperty(beanName + ".class");
        String params = props.getProperty(beanName + ".params");
        Class<?> clazz = Class.forName(className);
        if (params != null) {
            // 有参构造
            String[] paramArray = params.split(",");
            Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
            return constructor.newInstance(paramArray[0], Integer.parseInt(paramArray[1].trim()));
        } else {
            return clazz.newInstance();
        }
    }
    public static void main(String[] args) throws Exception {
        SimpleIOC container = new SimpleIOC("ioc.properties");
        UserService user = (UserService) container.getBean("user");
        user.sayHello();
    }
}
