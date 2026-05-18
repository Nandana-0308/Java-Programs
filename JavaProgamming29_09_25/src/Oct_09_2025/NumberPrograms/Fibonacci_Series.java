package Oct_09_2025.NumberPrograms;

import java.util.Scanner;

public class Fibonacci_Series {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("How many fibonacci numbers do you want : ");
		int a = sc.nextInt();

		int n1 = 0, n2 = 1, sum = 0;
		for (int i = 1; i <= a; i++) {
			System.out.print(n1 + " ");
			sum = n1 + n2;
			n1 = n2;
			n2 = sum;
		}

	}
}
