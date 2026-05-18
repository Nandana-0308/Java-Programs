package Oct_03_2025.NumberPrograms;

import java.util.Scanner;

public class printEvenDigit {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		while (n > 0) {
			int reminder = n % 10;
			if (reminder % 2 == 0) {
				System.out.println(reminder);
			}
			n = n / 10;
		}
	}
}
