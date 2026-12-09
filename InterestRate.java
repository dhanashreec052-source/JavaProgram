
package com.myfirstproject;

import java.util.Scanner;

public class InterestRate {

    public static void main(String[] args) {

        // Creating Scanner object to accept input
        Scanner sc = new Scanner(System.in);

        int age;
        String gender;

        // Accepting age from the user
        System.out.print("Enter your age: ");
        age = sc.nextInt();

        // Accepting gender from the user
        System.out.print("Enter your gender (Male/Female): ");
        gender = sc.next();

        // Checking if age is below 60
        if (age < 60) {
            System.out.println("Rate of Interest: 5%");
        }

        // Checking if age is above 60 and gender is Male
        else if (age > 60 && gender.equalsIgnoreCase("Male")) {
            System.out.println("Rate of Interest: 9%");
        }

        // Checking if age is above 60 and gender is Female
        else if (age > 60 && gender.equalsIgnoreCase("Female")) {
            System.out.println("Rate of Interest: 9.5%");
        }

        // If age is exactly 60
        else {
            System.out.println("Age is exactly 60. No condition specified.");
        }

        // Closing the Scanner
        sc.close();

    }
}


