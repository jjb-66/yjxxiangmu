package com.yjxxt.pro260330;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
/**
 * @author harry
 * @data 2026/3/30
 * @description
 */
public class CharStreamCopy {
    public static void main(String[] args) {
        try (FileReader fr = new FileReader("src/main/java/com/yjxxt/pro260330/aaa");
             FileWriter fw = new FileWriter("src/main/java/com/yjxxt/pro260330/bbb")) {
            char[] buffer = new char[1024];
            int len;
            while ((len = fr.read(buffer)) != -1) {
                fw.write(buffer, 0, len);
            }
            System.out.println("文本文件复制完成！");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
