package com.yjxxt.pro260324;

/**
 * @author harry
 * @data 2026/3/24
 * @description
 */
public class CustomCache {
    public static class MyInterger{
        private int value;

        public static MyInterger[] cache = new MyInterger[256];
        static{
            for(int i = 0; i < cache.length; i++){
                cache[i] = new MyInterger(i - 128);
            }
        }

        private MyInterger(int value){
            this.value = value;
        }

        public static MyInterger valueOf(int value){
            if(value >= -128 && value < 127){
                return cache[value + 128];
            }
            return new MyInterger(value);
        }

        public int intValue(){
            return value;
        }

        @Override
        public String toString(){
            return Integer.toString(value);
        }
    }
    public static void main(String[] args) {
        MyInterger a = MyInterger.valueOf(100);
        MyInterger b = MyInterger.valueOf(100);
        System.out.println("缓存内 100：" + (a == b));

        MyInterger c = MyInterger.valueOf(200);
        MyInterger d = MyInterger.valueOf(200);
        System.out.println("缓存外200：" + (c == d));
        System.out.println("值:" + a.intValue() + ", " + c.intValue());
    }
}
