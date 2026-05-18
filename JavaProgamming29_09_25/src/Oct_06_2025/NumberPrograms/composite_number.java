package Oct_06_2025.NumberPrograms;

import java.util.Scanner;

public class composite_number {

	public static void main(String[] args) {
		// composite numbers
		// given number is having more than two factors
		// opposite of prime numbers
		// ex : n=6 ,factors => 1,2,3,6 --> composite number
		// n=5 , factors => 1,5 --> prime number
		//

		Scanner sc = new Scanner(System.in);
		int c = 0;
		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				c++;
			}
		}
		if (c > 2) {
			System.out.println(n + " is a composite number ");
		} else {
			System.out.println(n + " is not a composite  number ");
		}

	}

}
