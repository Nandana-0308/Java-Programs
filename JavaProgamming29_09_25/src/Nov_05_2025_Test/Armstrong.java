package Nov_05_2025_Test;

import java.util.Scanner;

public class Armstrong {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		System.out.println("Enter the number : ");
		int num = sc.nextInt();
		int n = num;

		int c = 0;
		while (n > 0) {
			n /= 10;
			c++;
		}
		n = num;

		for (int i = 0; i < c; i++) {
			int rem = n % 10;
			int pow = 1;
			for (int j = 0; j < c; j++) {
				pow *= rem;
			}
			sum += pow;
			n /= 10;
		}
		if (sum == num)
			System.out.println(num + " is Armstrong number ");
		else
			System.out.println(num + " is not Armstrong number ");

	}
}
