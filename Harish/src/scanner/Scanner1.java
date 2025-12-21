package scanner;

import java.util.Scanner;

public class Scanner1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        String[] subjects = {"Marathi", "English", "Maths", "Science", "History"};
        float[] marks = new float[5];
        int attempts;

        for (int i = 0; i < subjects.length; i++) {
            attempts = 3; // 3 attempts for each subject

            while (attempts > 0) {
                System.out.print("Enter marks for " + subjects[i] + " (0–100): ");
                float input = sc.nextFloat();

                if (input >= 0 && input <= 100) {
                    marks[i] = input;
                    break; // move to next subject
                } else {
                    attempts--;
                    if (attempts > 0) {
                        System.out.println("❌ Invalid marks! You have " + attempts + " attempts left.");
                    } else {
                        System.out.println("⚠️ Too many invalid attempts for " + subjects[i] + ". Program stopped.");
                        sc.close();
                        return; // stop program completely
                    }
                }
            }
        }

        // Calculate percentage
        float total = 0;
        for (float m : marks) {
            total += m;
        }
        float percentage = total / subjects.length;

        System.out.println("\n✅ All marks entered successfully.");
        System.out.println("Total Marks = " + total + "/500");
        System.out.println("Percentage = " + percentage + "%");

        sc.close();

	}

}
