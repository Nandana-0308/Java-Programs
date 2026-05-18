package Oct_04_2025.NumberPrograms;

import java.util.Scanner;

public class spyNumber {
	public static void main(String[] args) {
		/*
		 * spy number => sum of digits = product of digits ex: n=123 sum of digits =
		 * 1+2+3 = 6 product of digits = 1*2*3 = 6 so 123 is a spy number
		 */

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int sum = 0;
		int pro = 1;
		while (n > 0) {
			int x = n % 10;
			sum += x;
			pro *= x;
			n /= 10;
		}

		if (sum == pro)
			System.out.println("This is a spy number ");

		else
			System.out.println("This is not a spy number ");

	}
}
