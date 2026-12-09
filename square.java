package com.myfirstproject;

import java.util.Scanner;

public class square {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//system.in is used to take input from the user
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		//conditions to check wheather the number is even or odd
		if (num % 2 == 0) {
            int square = num * num;
            System.out.println("Square of even number is: " + square);
        } else {
            System.out.println("Number is odd");
        }

        sc.close();

	}

}
