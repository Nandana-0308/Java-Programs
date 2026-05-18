package Oct_07_2025.NumberPrograms;

import java.util.Scanner;

public class factorial {

	public static void main(String[] args) {
		// factorial
		// product of all positive numbers from 1 to till that number
		// 5!= 1*2*3*4*5= 120

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int a = sc.nextInt();

		int fact = 1;
		for (int i = 1; i <= a; i++) {
			fact *= i;
		}
		System.out.println("Factorial of " + a + " is " + fact);

	}

}
