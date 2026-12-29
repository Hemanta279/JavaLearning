package com.Hemanta;

public class Overloading {
    public static void main(String[] args) {
        fun(10);

    }
    static void fun(int a){
        System.out.println(a);
        System.out.println("first one");
    }
    static void fun(String name){
        System.out.println(name);
        System.out.println("second one");
    }
}
