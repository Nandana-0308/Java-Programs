package Oct_07_2025.NumberPrograms;

import java.util.Scanner;

public class sum_Of_DigitFactorial {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int a = sc.nextInt();

		int sum = 0;
		for (int i = a; i > 0; i /= 10) { // for each last digit
			int digit = i % 10;
			int fact = 1;
			int j = 1;
			while (j <= digit) {
				fact *= j;
				j++;
			}
			System.out.println(digit + " -> " + fact);
			sum += fact;

		}
		System.out.println("The sum of factorials of the digit is " + sum);
	}
}
