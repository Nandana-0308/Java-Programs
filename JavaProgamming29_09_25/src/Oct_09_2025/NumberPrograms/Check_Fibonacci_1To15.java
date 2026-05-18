package Oct_09_2025.NumberPrograms;

import java.util.Scanner;

public class Check_Fibonacci_1To15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the value to search : ");
		int n = sc.nextInt();

		int sum = 0, n1 = 0, n2 = 1;
		boolean flag = false;

		for (int i = 1; i <= 15; i++) {
			if (n1 == n) {
				flag = true;
				break;
			}

			sum = n1 + n2;
			n1 = n2;
			n2 = sum;
		}
		if (flag == true)
			System.out.println(n + " is Fibonacci Number ");
		else
			System.out.println(n + " is not Fibonacci Number ");

	}
}
