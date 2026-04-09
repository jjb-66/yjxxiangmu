package com.yjxxt.pro260327;

import java.util.ArrayList;
import java.util.List;

/**
 * @author harry
 * @data 2026/3/27
 * @description
 */
public class GenericMethodDemo {
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static <T> List<T> arrayToList(T[] array) {
        List<T> list = new ArrayList<>();
        for (T t : array) {
            list.add(t);
        }
        return list;
    }

    public static <T> void printArray(T[] array) {
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static double sumOfList(List<? extends Number> list) {
        double sum = 0.0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void addNumbers(List<? super Integer> list) {
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }
    }
    public static void main(String[] args) {

        Integer[] ints = {1, 2, 3, 4, 5};
        System.out.print("交换前：");
        printArray(ints);
        swap(ints, 0, 4);
        System.out.print("交换后：");
        printArray(ints);
        String[] strs = {"A", "B", "C"};
        swap(strs, 0, 2);
        printArray(strs);

        List<String> list = arrayToList(strs);
        System.out.println("List: " + list);

        List<Integer> intList = List.of(1, 2, 3, 4, 5);
        List<Double> doubleList = List.of(1.1, 2.2, 3.3);
        System.out.println("intList和：" + sumOfList(intList));
        System.out.println("doubleList和：" + sumOfList(doubleList));

        List<Number> numList = new ArrayList<>();
        addNumbers(numList);
        System.out.println("numList: " + numList);
    }
}