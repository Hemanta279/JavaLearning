package com.Hemanta;
import java.util.Scanner;
public class Conditional {
    public static void main(String[] args) {
        /*
        int salary = 25400;
        if (salary > 20000){
            salary += 1000;
        } else {
            salary += 500;
        }
        System.out.println(salary);

         */
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
/*
        int max = a;
        if(b > max){
            max = b;
        }
        if(c > max){
            max = c;
        }
        System.out.println(max);

 */
        int max = Math.max(c,Math.max(a,b));
        System.out.println(max);
    }
}
