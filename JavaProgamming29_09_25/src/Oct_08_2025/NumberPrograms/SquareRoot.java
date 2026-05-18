package Oct_08_2025.NumberPrograms;

import java.util.Scanner;

public class SquareRoot {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		for (int i = 1; i <= n / 2; i++) {
			if (i * i == n) {
				System.out.println("Squareroot of " + n + " is " + i);
			}
		}
	}
}
