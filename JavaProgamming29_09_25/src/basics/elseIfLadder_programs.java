package basics;

import java.util.Scanner;

public class elseIfLadder_programs {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

// 1. WAJP check student is pass or fail based on  student grade ?
//		I/p:-'B'    O/p:-Second Class

//		System.out.println("Enter the grade : ");
//		char grade = sc.next().charAt(0);
//
//		if (grade == 's' || grade == 'S') {
//			System.out.println("Distinction");
//		} else if (grade == 'a' || grade == 'A') {
//			System.out.println("First Class");
//		}
//
//		else if (grade == 'b' || grade == 'B') {
//			System.out.println("Second class");
//		}
//
//		else if (grade == 'c' || grade == 'C') {
//			System.out.println("Fail");
//		} else {
//			System.out.println("Wrong grade");
//		}

// 2. WAJP Take input from user as character ,check that character 
//		belong to uppercase or lower case or number or special character
//		I/p:-'A'    O/p:-Uppercase
//		I/p:-'$'     O/p:-Special character

//		System.out.println("Enter the character : ");
//		char c = sc.next().charAt(0);
//
//		if (c >= 'a' && c <= 'z') {
//			System.out.println("Lowercase");
//		} else if (c >= 'A' && c <= 'Z') {
//			System.out.println("Uppercase");
//		} else if (c >= '1' && c <= '9') {
//			System.out.println("Number");
//		} else {
//			System.out.println("Special character");
//		}

// 3.  WAJP take input from user as integer based on that number print particular month
//		I/p:-6   O/p:-June

//		System.out.println("Enter the number between 1 to 12 :");
//		int num = sc.nextInt();
//
//		if (num == 1) {
//			System.out.println("January");
//		} else if (num == 2) {
//			System.out.println("February");
//		} else if (num == 3) {
//			System.out.println("March");
//		} else if (num == 4) {
//			System.out.println("April");
//		} else if (num == 5) {
//			System.out.println("May");
//		} else if (num == 6) {
//			System.out.println("June");
//		} else if (num == 7) {
//			System.out.println("July");
//		} else if (num == 8) {
//			System.out.println("August");
//		} else if (num == 9) {
//			System.out.println("September");
//		} else if (num == 10) {
//			System.out.println("October");
//		} else if (num == 11) {
//			System.out.println("November");
//		} else if (num == 12) {
//			System.out.println("December");
//		} else {
//			System.out.println("Wrong number");
//		}

// 4. Largest among Three number
//		 Int a=10,b=20,c=5;
//		 o/p : b is largest

		System.out.println("Enter the  numbers ");
		System.out.println("a = ");
		int a = sc.nextInt();
		System.out.println("b = ");
		int b = sc.nextInt();
		System.out.println("c = ");
		int c = sc.nextInt();

		if (a > b && a > c) {
			System.out.println(a + " is greater ");
		} else if (b > a && b > c) {
			System.out.println(b + " is greater");
		} else {
			System.out.println(c + " is greater");
		}

	}
}
