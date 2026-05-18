package Oct_29_30_2025.String_Programs;

import java.util.Scanner;

public class Convert_To_UpperCase {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the String : ");
		String str = sc.nextLine();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'a' && ch <= 'z') {
				int c = ch - 32;
				System.out.print((char) c);
			} else
				System.out.print(ch);
		}
	}
}
