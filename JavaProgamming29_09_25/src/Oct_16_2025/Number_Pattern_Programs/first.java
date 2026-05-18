package Oct_16_2025.Number_Pattern_Programs;

import java.util.Scanner;

public class first {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = 1;

		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				System.out.print(i + " ");
			}
			System.out.println();
		}

		System.out.println("--------------------------------------------------------------");

		for (int i = 1; i <= n; i++) {
			num = 1;
			for (int j = 1; j <= n; j++) {
				System.out.print(num + " ");
				num++;
			}
			System.out.println();
		}

		System.out.println("--------------------------------------------------------------");

		for (int i = 1; i <= n; i++) {

			for (int j = 1; j <= n; j++) {
				System.out.print(num + " ");
				num++;
			}
			System.out.println();
		}

	}
}
