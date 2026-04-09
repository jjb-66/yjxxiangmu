package com.yjxxt.pro260313;

import java.io.File;

/**
 * @author harry
 * @data 2026/3/13
 * @description
 */
public class DirectoryTraversal {
    public static void listFiles(String path, String prefix) {
        File file = new File(path);
        if (!file.exists()) {
            System.out.println("⽂件不存在：" + path);
            return;
        }
        if (file.isFile()) {
            System.out.println(prefix + "📄 " + file.getName());
        } else {
            System.out.println(prefix + "📁 " + file.getName());
            File[] files = file.listFiles();
            if (files != null) {
                for (File f : files) {
                    listFiles(f.getAbsolutePath(), prefix + " ");
                }
            }
        }
    }
    public static void main(String[] args) {
        String path = "."; // 当前⽬录
        listFiles(path, "");
    }
}
