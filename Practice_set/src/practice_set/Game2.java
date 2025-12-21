package practice_set;

import java.util.Scanner;
import java.util.Random;

public class Game2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();

		String[] values = { "rock", "paper", "Scissor" };

		System.out.println("Welocome to Rock paper scissor game");
		System.out.println("Choose 0 for rock 1 for paper and 2 for the scissor");

		int userscore = 0;
		int compscore = 0;
		int rounds = 5;

		for (int a = 1; a <= 5; a++) {
			System.out.println("\n" + a + " round: ");

			System.out.println("Please choose any one");

			// user input we taking

			int userinput = sc.nextInt();

			// computoer input

			int compinput = r.nextInt(3);

			System.out.println("You choose==>" + values[userinput]);
			System.out.println("com choose==>" + values[compinput]);

			// draw the formula

			int result = ((userinput - compinput) + 3) % 3;

			if (result == 0) {
				System.out.println("Its tie");
			} else if (result == 1) {
				System.out.println("you won the game");
				userscore++;
			} else {
				System.out.println("com won the game");
				compscore++;
			}
			System.out.println("Userscore: " + userscore + "compscore: " + compscore);
		}
			// find result

			if (userscore > compscore) {
				System.out.println("\n "+"you won hurrey ");
			} else if (compscore > userscore) {
				System.out.println("you lose the game");
			} else {
				System.out.println("its tie");
			}

			sc.close();

		}

	}


