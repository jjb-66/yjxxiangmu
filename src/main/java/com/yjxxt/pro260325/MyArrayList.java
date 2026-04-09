package com.yjxxt.pro260325;

import java.util.Arrays;

/**
 * @author harry
 * @data 2026/3/25
 * @description
 */
public class MyArrayList<E> {
    private static final int DEFAULT_CAPACITY = 10;
    private Object[] elementData;
    private int size;
    public MyArrayList() {
        elementData = new Object[DEFAULT_CAPACITY];
    }
    public MyArrayList(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("容量不能为负数");
        }
        elementData = new Object[initialCapacity];
    }
    // 添加元素
    public boolean add(E e) {
        ensureCapacity(size + 1);
        elementData[size++] = e;
        return true;
    }
    // 指定位置添加
    public void add(int index, E e) {
        checkIndexForAdd(index);
        ensureCapacity(size + 1);
        // 移动元素
        System.arraycopy(elementData, index, elementData, index + 1, size - index);
        elementData[index] = e;
        size++;
    }
    // 获取元素
    @SuppressWarnings("unchecked")
    public E get(int index) {
        checkIndex(index);
        return (E) elementData[index];
    }
    // 修改元素
    @SuppressWarnings("unchecked")
    public E set(int index, E e) {
        checkIndex(index);
        E old = (E) elementData[index];
        elementData[index] = e;
        return old;
    }
    // 删除元素
    @SuppressWarnings("unchecked")
    public E remove(int index) {
        checkIndex(index);
        E old = (E) elementData[index];
        // 计算需要移动的元素个数
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(elementData, index + 1, elementData, index, numMoved);
        }
        elementData[--size] = null; // 让GC回收
        return old;
    }
    // 保证容量
    private void ensureCapacity(int minCapacity) {
        if (minCapacity > elementData.length) {
            grow(minCapacity);
        }
    }
    // 扩容
    private void grow(int minCapacity) {
        int oldCapacity = elementData.length;
        int newCapacity = oldCapacity + (oldCapacity >> 1); // 1.5倍
        if (newCapacity < minCapacity) {
            newCapacity = minCapacity;
        }
        elementData = Arrays.copyOf(elementData, newCapacity);
        System.out.println("扩容到：" + newCapacity);
    }
    // 检查索引
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引越界：" + index + "，size：" + size);
        }
    }
    private void checkIndexForAdd(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("索引越界：" + index + "，size：" + size);
        }
    }
    public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(elementData[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        MyArrayList<String> list = new MyArrayList<>(5);
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        System.out.println(list);


        list.add(2, "X");
        System.out.println("插⼊后：" + list);

        list.remove(3);
        System.out.println("删除后：" + list);

        System.out.println("get(1): " + list.get(1));
        list.set(1, "Y");
        System.out.println("修改后：" + list);

        System.out.println("size: " + list.size());
    }
}
