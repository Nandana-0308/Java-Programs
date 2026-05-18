package basics;

import java.util.Scanner;

public class nestedIf_programs {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

// 1. Check Person is eligible for  donate blood or not
//		(Weight should be greater than 50kg and bgroup should be O+
//				I/p:-weight 50 , bgroup O+
//				o/p:-not eligible to donate

//		System.out.println("Enter the weight :");
//		int w = sc.nextInt();
//		System.out.println("Enter the blood group (A+,A-,B+,B- ....) : ");
//		String bg = sc.next();
//
//		if (w >= 50) {
//			if (bg.equals("O+") || bg.equals("o+")) {
//				System.out.println("Eligible to donate ");
//			}
//
//		} else {
//			System.out.println("Not eligible to donate ");
//		}

// 2. Take input from user as integer, check that number is even or odd 
//		if it is even check that number is divisible by 6 or not.
//		if it is odd check that number is divisible by 3 or not
//		 
//		I/p:-12   O/p:-Given number is even and it is divisible by 6
//		I/p:-4     O/p:-Given number is even but it is not divisible by 6
//		I/p:-9     O/p:-Given number is odd and it is divisible by 3
//		I/p:-13     O/p:-Given number is odd but  it is  not divisible by 3

		System.out.println("Enter the number : ");
		int num = sc.nextInt();

		if (num % 2 == 0) {
			if (num % 6 == 0) {
				System.out.println(" Given number is even and it is divisible by 6");
			} else {
				System.out.println("Given number is even but it is not divisible by 6");
			}
		} else {
			if (num % 3 == 0) {
				System.out.println("Given number is odd and it is divisible by 3");
			} else {
				System.out.println("Given number is odd but  it is  not divisible by 3");
			}
		}

	}
}
