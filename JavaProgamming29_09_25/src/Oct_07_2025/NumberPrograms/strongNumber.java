package Oct_07_2025.NumberPrograms;

import java.util.Scanner;

public class strongNumber {
	public static void main(String[] args) {
		// Strong Number => Sum of factorial of each digit is equal to number itself.

//		  ex : n=145 
//		  5!->120 
//		  4!->24 
//		  1!->1 
//		  ------ 
//		  sum of factorials of digits = 120+24+1=145 
//		  sum of digits = number =145 
//		   so 145 is strong number
//		

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int a = sc.nextInt();

		int sum = 0;
		for (int i = a; i > 0; i /= 10) { // for each last digit
			int digit = i % 10;
			int fact = 1;
			int j = 1;
			while (j <= digit) { // for factorial of digit
				fact *= j;
				j++;
			}
			System.out.println(digit + " -> " + fact);
			sum += fact;

		}
		if (sum == a)
			System.out.println(a + " is Strong number");
		else
			System.out.println(a + " is not strong number");

	}
}
