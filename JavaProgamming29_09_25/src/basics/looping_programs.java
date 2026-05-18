package basics;

import java.util.Scanner;

public class looping_programs {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

// 1. WAJP To Print Even Number Between The Range

//		System.out.println("Enter the starting range : ");
//		int start = sc.nextInt();
//		System.out.println("Enter the ending range : ");
//		int end = sc.nextInt();
//
//		for (int i = start; i <= end; i++) {
//			if (i % 2 == 0) {
//				System.out.println(i);
//			}
//		}

// 2. WAJP To Find Sum Of Even Number?
//		System.out.println("Enter a number : ");
//		int num = sc.nextInt();
//		int sum = 0;
//
//		for (int i = 0; i <= num; i++) {
//			if (i % 2 == 0) {
//				sum = sum + i;
//			}
//		}
//		System.out.println("Sum of even numbers = " + sum);

// 3. WAJP To Print Odd Number Between The Range

//		System.out.println("Enter the starting range : ");
//		int start = sc.nextInt();
//		System.out.println("Enter the ending range : ");
//		int end = sc.nextInt();
//
//		for (int i = start; i <= end; i++) {
//			if (i % 2 != 0) {
//				System.out.println(i);
//			}
//		}

// 4. WAJP To Find Sum Of Even Number?
//		System.out.println("Enter a number : ");
//		int num = sc.nextInt();
//		int sum = 0;
//
//		for (int i = 0; i <= num; i++) {
//			if (i % 2 != 0) {
//				sum = sum + i;
//			}
//		}
//		System.out.println("Sum of odd numbers = " + sum);

//  multiiplication table
		System.out.println("Enter the number to print its multiplication table : ");
		int num = sc.nextInt();
		System.out.println("Multiplication Table of " + num);
		for (int i = 1; i <= 10; i++) {
			System.out.println(i + " * " + num + " = " + i * num);
		}
	}

}
