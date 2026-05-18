package Oct_10_2025.NumberPrograms;

import java.util.Scanner;

public class Happy_Sad {

//Happy Numbers : is a number that becomes 1 when we keep adding the squares of its digits again and again.

// Sad Number : is a number that never becomes 1 — it just goes in a loop.

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number : ");
		int n = sc.nextInt();
		System.out.print(n + " -> ");
		while (true) {
			int sum = 0;
			while (n > 0) {
				int rem = n % 10;
				int sq = rem * rem;
				sum += sq;
				n /= 10;
			}
			System.out.print(sum + " -> ");
			if (sum == 1) {
				System.out.println("Happy Number ");
				break;
			} else if (sum == 4) {
				System.out.println("Sad Number ");
				break;
			} else {
				n = sum;
			}
		}

	}
}
