package Oct_03_2025.NumberPrograms;

import java.util.Scanner;

public class StartingEvenOrOdd {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = s.nextInt();
		while (n > 10) {
			n /= 10;
		}
		if (n % 2 == 0) {
			System.out.println(n + " is even number");
		} else {
			System.out.println(n + " is odd number");
		}
	}

}
