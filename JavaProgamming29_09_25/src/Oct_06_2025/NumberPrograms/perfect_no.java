package Oct_06_2025.NumberPrograms;

import java.util.Scanner;

public class perfect_no {
	public static void main(String[] args) {
		// perfect number => Sum of factors except that number is equals to given number
		// factors of 6 -> 1,2,3,6 ---- sum of these numbers except 6 --- 1 + 2 + 3 = 6
		// factors of 28 -> 1,2,4,7,14 ,28 ---- sum= 1+3+4+7+14 = 28

		Scanner sc = new Scanner(System.in);
		int sum = 0;

		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		if (sum == n) {
			System.out.println(n + " is a perfect number ");
		} else {
			System.out.println(n + " is not a perfect number ");
		}
	}
}
