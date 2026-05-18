package Oct_07_2025.NumberPrograms;

import java.util.Scanner;

public class Reverse_a_number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		int i = n;
		int rev = 0;
		while (i > 0) {
			int rem = i % 10;
			rev = (rev * 10) + rem;
			i /= 10;

		}
		System.out.println(rev);
	}
}
