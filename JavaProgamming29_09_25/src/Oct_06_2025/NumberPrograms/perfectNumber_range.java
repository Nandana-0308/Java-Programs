package Oct_06_2025.NumberPrograms;

import java.util.Scanner;

public class perfectNumber_range {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the starting range : ");
		int a = sc.nextInt();

		System.out.println("Enter the ending range : ");
		int b = sc.nextInt();

		for (int i = a; i <= b; i++) {
			for (int j = 1; j < a; j++) {
				if (a % j == 0) {
					System.out.println(a + " ");
				}

			}
		}

	}

}
