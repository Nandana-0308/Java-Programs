package Oct_06_2025.NumberPrograms;

import java.util.Scanner;

public class factor {

	public static void main(String[] args) {
//A factor is a number that divides another number exactly (without leaving a remainder).

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		System.out.print("The factors of " + n + " are ");

		for (int i = 1; i <= n; i++) {

			if (n % i == 0) {
				System.out.print(" " + i);

			}
		}

	}

}
