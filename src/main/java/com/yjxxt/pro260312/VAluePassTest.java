package com.yjxxt.pro260312;

/**
 * @author harry
 * @data 2026/3/12
 * @description
 */
public class VAluePassTest {
    public static void main(String[] args) {
        int num = 10;
        System.out.println("调用前num:" + num);
        changePrimitive(num);
        System.out.println("调用后num:" + num);

        String str = "hello";
        System.out.println("\n调用前str:" + str);
        changeString(str);
        System.out.println("调用后str:" + str);

        int[] arr = {1,2,3};
        System.out.println("\n调用前arr[0]:" + arr[0]);
        changeArray(arr);
        System.out.println("调用后arr[0]:" + arr[0]);

        int[] arr2 = {1,2,3};
        System.out.println("\n调用前arr2地址:" + arr2);
        changeReference(arr2);
        System.out.println("调用后arr2地址:" + arr2);
        System.out.println("调用后arr2[0]:" + arr2[0]);
    }
    public static void changePrimitive(int num){
        num = 20;
        System.out.println("方法中num:" + num);
    }
    public static void changeString(String str){
        str = "world";
        System.out.println("方法中str:" + str);
    }
    public static void changeArray(int[] arr){
        arr[0] = 100;
        System.out.println("方法中arr[0]:" + arr[0]);
    }
    public static void changeReference(int[] arr){
        arr = new int[]{100,200,300};
        System.out.println("方法内新地址:" + arr);
    }
}
