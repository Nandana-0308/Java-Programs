package Oct_06_2025.NumberPrograms;

import java.util.Scanner;

public class count_factor {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int c = 0;
		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				c++;
			}
		}
		System.out.println("The count of factors of " + n + " is " + c);
	}
}
