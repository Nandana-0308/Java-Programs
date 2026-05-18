package Oct_09_2025.NumberPrograms;

import java.util.Scanner;

public class Amstrong_Number {
	// Amstrong Number : Armstrong number (also called a Narcissistic number) is a
	// number that is equal to the sum of its own digits raised to the power of the
	// number of digits.
	// ex = 153
	// 1^3+5^3+3^3=1+125+27=153
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		int ex = 0, sum = 0;
		int n1 = n, temp = n;

		// step 1 : count the digits
		while (n > 0) {
			n = n / 10;
			ex++;
		}

		// step 2 : find the power of each digit
		while (n1 > 0) {
			int rem = n1 % 10;

			// power program
			int pow = 1;
			for (int i = 1; i <= ex; i++) {
				pow *= rem;
			}

			System.out.println(rem + " -> " + pow);
			sum += pow;
			n1 /= 10;
		}
		System.out.println("____________________________________________");
		System.out.println("Sum is " + sum);

		// step 3 : compare given number and the sum
		if (sum == temp)
			System.out.println(temp + " is Armstrong Number ");
		else
			System.out.println(temp + " is not Armstrong Number ");

	}
}
