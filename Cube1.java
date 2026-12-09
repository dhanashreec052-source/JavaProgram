package com.myfirstproject;
import java.util.Scanner;
public class Cube1 {

	public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
        int num;
     //system.in is used to take input from the user
        do {
            System.out.print("Enter a number: ");
            num = sc.nextInt();

            if (num < 0) {
                System.out.println("Negative number! Please re-enter.");
            }

        } while (num < 0);

        int cube = num * num * num;

        System.out.println("Cube of the number is: " + cube);

        sc.close();
   


	}

}
