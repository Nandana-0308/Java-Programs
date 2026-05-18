package Oct_03_2025.NumberPrograms;

import java.util.Scanner;

public class lastDigitRemove {

	public static void main(String[] args) {

		// extract the last digit from the number
		// hind: when we are dividing the number with 10 it will give last digit as
		// reminder

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number : ");
//		int num = sc.nextInt();
//
//		int coeff = num / 10;
//		System.out.println("The number after removing the last digit " + num + " is " + coeff);

		int n = sc.nextInt();
		System.out.println("Before removing the last digit :" + n);
		n = n / 10;
		System.out.println("After removing the last digit : " + n);

	}

}
