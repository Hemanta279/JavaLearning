package com.Hemanta;
import java.util.Scanner;
public class Input {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Please enter the roll no: ");
        int rollno = in.nextInt();
        System.out.println("The roll number is " + rollno);
    }
}
