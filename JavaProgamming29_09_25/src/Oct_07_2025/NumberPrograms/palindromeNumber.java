package Oct_07_2025.NumberPrograms;

import java.util.Scanner;

public class palindromeNumber {
	public static void main(String[] args) {
		// Palindrom Number : Given number is equal to its reverse
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the numebr : ");
		int n = sc.nextInt();
		int temp = 0; // to store the reverse number

		int i = n;
		int rev = 0;
		while (i > 0) { // for findout the reverse // we can also do it without storing the n in i ,
						// that is changing the value in the n itself
			int rem = i % 10;
			rev = rev * 10 + rem;
			i /= 10;
		}
		temp = rev;
		if (temp == n)
			System.out.println(n + " is Palindrome Number");
		else
			System.out.println(n + " is not Palindrome Number");

	}
}
