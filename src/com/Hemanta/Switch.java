package com.Hemanta;
import java.util.Scanner;
public class Switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fruits = sc.next();
        switch(fruits){
            case "Mango":
                System.out.println("King of Fruits");
                break;
            case "Apple":
                System.out.println("A sweet red fruit");
                break;
            case "Banana":
                System.out.println("A long yellow fruit");
                break;
                default:
                    System.out.println("Enter a valid fruit");

        }
    }
}
