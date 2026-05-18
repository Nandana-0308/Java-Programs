package Oct_09_2025.NumberPrograms;

import java.util.Scanner;

public class Power_of_Given_Base_Value {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the  Base : ");
		int base = sc.nextInt();
		System.err.println("Enter the exponent : ");
		int ex = sc.nextInt();

		int pow = 1;

		for (int i = 1; i <= ex; i++) {
			pow *= base;
		}
		System.out.println(base + " power " + ex + " is " + pow);
	}
}
