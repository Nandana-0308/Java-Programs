package Oct_06_2025.NumberPrograms;

import java.util.Scanner;

public class prime_number {
	public static void main(String[] args) {

		// prime number
		// if the number is divisible by 1 and itself.
		// or the number have only 2 factors

		Scanner sc = new Scanner(System.in);
		int c = 0;
		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				c++;
			}
		}
		if (c == 2) {
			System.out.println(n + " is a prime number ");
		} else {
			System.out.println(n + " is not a prime number ");
		}
	}
}
