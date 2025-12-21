package Datatype;

import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in); // create scanner

        // Take integer input
        System.out.println("Enter your age:");
        int age = sc.nextInt();

        // Take float input
        System.out.println("Enter your marks:");
        float marks = sc.nextFloat();

        // Take string input (word)
        System.out.println("Enter your name:");
        String name = sc.next();

        // Print values
        System.out.println(age);
        System.out.println(marks);
        System.out.println(name);

        sc.close(); // close scanner
    }
}
