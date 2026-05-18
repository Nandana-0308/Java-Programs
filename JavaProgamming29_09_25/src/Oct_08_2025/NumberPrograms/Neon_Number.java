package Oct_08_2025.NumberPrograms;

import java.util.Scanner;

public class Neon_Number {

	public static void main(String[] args) {
		// Neon Number : Sum of digits of Square of a number is equal to given number
		// ex1 ==> n=8
		// 8^2 = 8*8 = 64
		// sum of digits = 6+4 =10
		// 8==10 false ,,, so 8 is not neon number

		// ex2 ==> n=9
		// 9^2 = 81
		// sum of digits = 8+1 =9
		// 9==9 true ,, so 9 is neon number

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int sq = n * n;
		int sum = 0;
		while (sq > 0) {
			int rem = sq % 10;
			sum += rem;
			sq /= 10;

		}
		if (sum == n) {
			System.out.println(n + " is Neon Number ");
		} else {
			System.out.println(n + " is not a Neon Number");
		}

	}

}
