package com.yjxxt.pro260325;

import java.util.ArrayList;
import java.util.List;

/**
 * @author harry
 * @data 2026/3/25
 * @description
 */
public class Test {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("B");
        list.add("D");
//// 遍历时删除
//        for (String s : list) {
//            if ("B".equals(s)) {
//                list.remove(s); // 抛异常
//            }
////            System.out.println(s);
//        }
//        System.out.println("list = " + list);
        for (int i = 0; i < list.size(); i++){
            if ("B".equals(list.get(i))){
                list.remove(i--);
            }
        }
        System.out.println("list = " + list);
    }
}
