package com.Hemanta;
import java.util.Scanner;
public class Function {
    public static void main(String[] args) {
        sum();
        int ans = sum2();
        System.out.println(ans);
        int ans1 = sum3(12,13);
        System.out.println(ans1);
    }
    static void sum(){
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println(sum);
    }
    static int sum2() {
        Scanner in = new Scanner(System.in);
        int n1 = in.nextInt();
        int n2 = in.nextInt();
        int sum = n1 + n2;
        return sum;
    }
    static int sum3(int a, int b){
        int sum = a + b;
        return sum;
    }
}
