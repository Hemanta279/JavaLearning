package com.Hemanta;
import java.util.Arrays;
public class VarArgs {
    public static void main(String[] args) {
        fun(34,46,27,37,478,56);
        multiple(24,23,"Hello","Hii");

    }
    static void fun(int ...v){
        System.out.println(Arrays.toString(v));
    }
    static void multiple(int a, int b, String ...v){
        System.out.println(Arrays.toString(v));
    }
}
