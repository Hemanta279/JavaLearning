package com.Hemanta;
import java.util.Scanner;
import java.util.Arrays;
public class Array {
    public static void main(String[] args) {
        /*
        int[] arr = {2,4,5,6,2};
        change (arr);
        System.out.println(Arrays.toString(arr));

    }
    static void change(int[] num){
        num[0] = 99;

         */
        /*
        int[] rnos1 = new int[5];
        int[] rnos2 = {23,34,45,56,67};

         */
        /*
        int[] ros;
        ros = new int[5];
        System.out.println(ros[1]);
        String[] arr = new String[10];
        System.out.println(arr[0]);

         */
        /*
        Scanner sc= new Scanner(System.in);
        int[] arr = new int[10];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
            System.out.print(arr[i]);
        }

         */
        //aray of objects
        Scanner in = new Scanner(System.in);
        String[] str = new String[5];
        for(int i = 1; i < str.length; i++){
            str[i] = in.next();
        }
        System.out.println(Arrays.toString(str));
    }
}
