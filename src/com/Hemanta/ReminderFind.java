package com.Hemanta;
import java.util.Scanner;
public class ReminderFind {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        /*
        int n = 23543893;
        int count = 0;
        while(n > 0){
            int rem = n % 10;
            if(rem == 3){
                count++;
            }
            n = n / 10;
        }
        System.out.println(count);

         */
        //Reverse the Number
        int num = 12345678;
        int ans = 0;
        while(num > 0){
            int rem = num % 10;
            num/= 10;
            ans = ans * 10 + rem;
        }
        System.out.println(ans);
    }
}
