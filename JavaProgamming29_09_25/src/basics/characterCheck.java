package basics;

import java.util.Scanner;

public class characterCheck {
	public static void main(String[] args) {
		// 65 90 97 122 latter ch=09 digit else special charater
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the character : ");
		char c = sc.next().charAt(0);

		// using character

//		
//				if (c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z') {
//					System.out.println("Letter");
//				} else if (c >= '0' && c <= '9') {
//					System.out.println("Digit");
//				}
//		
//				else {
//					System.err.println("Special Character");
//				}

		// using ASCII value by (changing the character to integer ascii)

		int i = (char) c;

		if (i >= 65 && i <= 90 || i >= 97 && i <= 122) {
			System.out.println("Letter");
		} else if (i >= 0 && i <= 9) {
			System.out.println("Digit");
		} else {
			System.err.println("Special Character");
		}

	}
}
