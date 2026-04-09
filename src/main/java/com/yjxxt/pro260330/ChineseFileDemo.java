package com.yjxxt.pro260330;

import java.io.*;
/**
 * @author harry
 * @data 2026/3/30
 * @description
 */
public class ChineseFileDemo {
    public static void main(String[] args) {

        try (FileWriter fw = new FileWriter("chinese.txt")) {
            fw.write("你好，世界！\n");
            fw.write("Hello, World!\n");
            fw.write("Java IO流操作中文");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileReader fr = new FileReader("chinese.txt")) {
            char[] buffer = new char[1024];
            int len = fr.read(buffer);
            String content = new String(buffer, 0, len);
            System.out.println("读取内容：");
            System.out.println(content);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (InputStreamReader isr = new InputStreamReader(
                new FileInputStream("chinese.txt"), "UTF-8");
             BufferedReader br = new BufferedReader(isr)) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("行：" + line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
