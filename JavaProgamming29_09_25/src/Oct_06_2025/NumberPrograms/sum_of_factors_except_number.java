package Oct_06_2025.NumberPrograms;

import java.util.Scanner;

public class sum_of_factors_except_number {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int sum = 0;

		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		System.out.print("The sum of factors of " + n + " are ");

		for (int i = 1; i < n; i++) {

			if (n % i == 0) {
				sum += i;

			}

		}
		System.out.println(sum);
	}
}
