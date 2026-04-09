package com.yjxxt.pro260324;

import java.util.ArrayList;
import java.util.List;

/**
 * @author harry
 * @data 2026/3/24
 * @description
 */
public class WrapperInCollection {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        Integer num1 = null;
        int n1 = num1;
        list.add(10);
        list.add(20);
        list.add(30);

        int sum = 0;
        for (Integer num : list) {
            try {
                int n = num;
                System.out.println("值:" + n);
            }catch (NullPointerException e ){
                System.out.println("遇到null，跳过");
            }

        }

    }
}
