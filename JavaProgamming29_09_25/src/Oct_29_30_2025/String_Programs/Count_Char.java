package Oct_29_30_2025.String_Programs;

import java.util.Scanner;

public class Count_Char {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the String : ");
		String str = sc.nextLine();

		int c = 0, d = 0, s = 0;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
				c++;
			} else if (ch >= '0' && ch <= '9') {
				d++;
			} else {
				s++;
			}
		}

		System.out.println("Count of Letters : " + c);
		System.out.println("Count of Numbers : " + d);
		System.out.println("Count of Special Characters : " + s);
	}
}
