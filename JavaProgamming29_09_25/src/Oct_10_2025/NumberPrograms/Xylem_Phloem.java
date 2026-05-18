package Oct_10_2025.NumberPrograms;

import java.util.Scanner;

public class Xylem_Phloem {
	// Xylem : the sum of its outer digits equals the sum of its inner digits
	// else -> Phloem
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int temp = n; // to use the number at last , because we are changing the n value in the
						// following code

		int firstDigit = 0, lastDigit = 0, i = 0;
		int innerSum = 0, outerSum = 0;

		lastDigit = n % 10;
		n /= 10;
		for (i = n; i > 10; i /= 10) { // i>10 -- to avoid the first digit to store it in the 'firstDigit'
			int rem = i % 10;
			innerSum += rem;
		}
		firstDigit = i;

		outerSum = firstDigit + lastDigit;

		if (innerSum == outerSum)
			System.out.println(temp + " is Xylem number ");
		else
			System.out.println(temp + " is Phloem number ");
	}
}
