package Oct_03_2025.NumberPrograms;

import java.util.Scanner;

public class sumOfNnumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number : ");
		int n = sc.nextInt();
		int sum = 0;
		for (int i = 0; i <= n; i++) {
			sum += i;
		}
		System.out.println("Sum of N natural numbers is : " + sum);
	}
}
