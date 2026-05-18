package basics;

import java.util.Scanner;

public class if_programs {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

// 1.If	WAJP to check whether an given integer number is even ,if even print "hi"  if not do nothing?

//		int num;
//		System.out.println("Enter the number : ");
//		num = sc.nextInt();
//
//		if (num % 2 == 0) {
//			System.out.println("hi");
//	}

// 2. WAJP to check given number is positive or not?

		System.out.println("Enter the number to check  is it even or odd ");
		int num = sc.nextInt();
		if (num > 0) {
			System.out.println("Positive");
		}

		if (num < 0) {
			System.out.println("Negative");
		}

	}
}
