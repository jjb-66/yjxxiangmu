package com.yjxxt.pro260313;

/**
 * @author harry
 * @data 2026/3/13
 * @description
 */
public class MonkeyPeach {
    public static int getPeach(int day) {
        if (day == 10) {
            return 1;
        }
        return (getPeach(day + 1) + 1) * 2;
    }

    public static void printProcess(int day){
        if (day > 10) return;
        int peach = getPeach(day);
        System.out.println("第" + day + "天：" + peach + "个桃⼦");
        printProcess(day + 1);
    }
    public static void main(String[] args) {
        System.out.println("猴⼦吃桃问题：");
        printProcess(1);
    }
}