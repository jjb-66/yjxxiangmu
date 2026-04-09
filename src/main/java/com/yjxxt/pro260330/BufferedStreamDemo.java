package com.yjxxt.pro260330;

import java.io.*;

/**
 * @author harry
 * @data 2026/3/30
 * @description
 */
public class BufferedStreamDemo {
    public static void main(String[] args) {
        String source = "src/main/java/com/yjxxt/pro260330/aaa";
        String target1 = "copy1.txt";
        String target2 = "copy2.txt";

        long time1 = copyWithoutBuffer(source, target1);
        System.out.println("无缓冲耗时：" + time1 + "ms");

        long time2 = copyWithBuffer(source, target2);
        System.out.println("有缓冲耗时：" + time2 + "ms");
    }
    public static long copyWithoutBuffer(String src, String dest) {
        long start = System.currentTimeMillis();
        try (FileInputStream fis = new FileInputStream(src);
             FileOutputStream fos = new FileOutputStream(dest)) {
            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return System.currentTimeMillis() - start;
    }
    public static long copyWithBuffer(String src, String dest) {
        long start = System.currentTimeMillis();
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(src));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest))) {
            byte[] buffer = new byte[8192];
            int len;
            while ((len = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return System.currentTimeMillis() - start;
    }
}
