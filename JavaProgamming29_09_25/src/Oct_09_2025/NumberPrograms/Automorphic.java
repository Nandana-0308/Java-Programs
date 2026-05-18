package Oct_09_2025.NumberPrograms;

import java.util.Scanner;

public class Automorphic {

	// Automorphic number : a number whose square "ends" with the original number
	// itself
//5: 5² = 25 (ends in 5)
//	6: 6² = 36 (ends in 6)
//	25: 25² = 625 (ends in 25)
//	76: 76² = 5776 (ends in 76)

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter the number : ");
		int a = sc.nextInt();

		int sq = a * a;
		while (a > 0) {
			int r1 = a % 10;
			int r2 = sq % 10;

			if (r1 == r2) {
				a /= 10;
				sq /= 10;
			} else
				break;
		}
		if (a == 0)
			System.out.println("This is Automorphic Number ");
		else
			System.out.println("this is not Automorphic Number ");
	}

}
