package com.myfirstproject;
import java.util.Scanner;
public class StudentsGrade {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks1, marks2, marks3,marks4,marks5;
        int total;
        double percentage;

        System.out.print("Enter marks of 5 subjects: ");

        marks1 = sc.nextInt();
        marks2 = sc.nextInt();
        marks3 = sc.nextInt();
        marks4 = sc.nextInt();
        marks5 = sc.nextInt();

        total = marks1 + marks2 + marks3 + marks4 +marks5;

        percentage = total / 5.0;

        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage);

        if (percentage >= 90) {
            System.out.println("Grade: A+");
        }
        else if (percentage >= 80) {
            System.out.println("Grade: A");
        }
        else if (percentage >= 70) {
            System.out.println("Grade: B");
        }
        else if (percentage >= 60) {
            System.out.println("Grade: C");
        }
        else if (percentage >= 40) {
            System.out.println("Grade: D");
        }
        else {
            System.out.println("Grade: Fail");
        }

        sc.close();
  

	}

}
