package logicalstatements.loops;

import java.util.Random;
import java.util.Scanner;

public class RandomNumberUsingDoWhile {

	public static void main(String[] args) {
		Random rs = new Random();
		Scanner sc = new Scanner(System.in);
		int guess = rs.nextInt(10);
		int i=0;
		
		do {
		System.out.println("Enter the number");
		 int n=sc.nextInt();
		 if(n==guess) {
			 System.out.println("congratulations");
			 break;
		 }else if(n>guess) {
			 System.out.println("too high");
		 }else {
			 System.out.println("too low");
		 }
			 i++;
		 }while(i<3); {
			 System.out.println("game over");
			 System.out.println("guess number is:"+guess);
			 
		 }
	}
}
