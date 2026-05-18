package Oct_03_2025.NumberPrograms;

import java.util.Scanner;

public class lastDigitExtraction {

	public static void main(String[] args) {

		// extract the last digit from the number
		// hind: when we are dividing the number with 10 it will give last digit as
		// reminder

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number : ");
		int num = sc.nextInt();

		int reminder = num % 10;
		System.out.println("The last digit of " + num + " is " + reminder);

	}

}
