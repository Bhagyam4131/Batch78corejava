package logicalstatements.loops;

import java.util.Random;
import java.util.Scanner;

public class RandomNumberGame {

	public static void main(String[] args) {
		Random rs = new Random();
		for (int i = 0; i < 3; i++) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the number");
			int guess = rs.nextInt(10);
			System.out.println(guess);

			int n = sc.nextInt();
			if (n == guess) {
				System.out.println("Congratulations!");
				break;

			} else if (n > guess) {
				System.out.println("Too high");
			} else {
				System.out.println("Too low");
			}
		}
		System.out.println("Game over");

	}

}
