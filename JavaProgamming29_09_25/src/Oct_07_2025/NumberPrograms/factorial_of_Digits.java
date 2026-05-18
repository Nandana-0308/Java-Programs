package Oct_07_2025.NumberPrograms;

import java.util.Scanner;

public class factorial_of_Digits {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int a = sc.nextInt();

		for (int i = a; i > 0; i /= 10) { // for each last digit
			int digit = i % 10;
			int fact = 1;
			int j = 1;
			while (j <= digit) { // for find out the factorial
				fact *= j;
				j++;
			}
			System.out.println(digit + " -> " + fact);

		}

	}
}
