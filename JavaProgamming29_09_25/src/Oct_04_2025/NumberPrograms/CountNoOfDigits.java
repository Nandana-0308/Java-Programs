package Oct_04_2025.NumberPrograms;

import java.util.Scanner;

public class CountNoOfDigits {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = s.nextInt();

		int count = 0;

		while (num > 0) {
			num /= 10;
			count++;
		}
		System.out.println(count);

		/*
		 * ex: initially count=0
		 * 
		 * 
		 * num=72314 72314>0 ? true num=72314/10=7231(7231.4 -> 4 removed , only
		 * quotient will be considered count = 0+1=1 7231>0 ? true num=7231/10=723(723.1
		 * -> 1 removed count=1+1=2 723>0 ? true num=723/10=72(72.3-> 3 removed )
		 * count=2+1=3 72>0 ? true num=72/10=7.2(7.2-> 2 removed) count=3+1=4 7>0 ? true
		 * num=7/10=0(0.7-> 7 removed) count=4+1=5 0>0 ? false stops the execution o/p:
		 * 5
		 * 
		 * 
		 */
	}
}
