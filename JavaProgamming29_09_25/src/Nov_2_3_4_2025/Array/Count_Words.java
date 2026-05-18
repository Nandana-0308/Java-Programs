package Nov_2_3_4_2025.Array;

import java.util.Scanner;

public class Count_Words {

	// steps

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the first string : ");
		String s = sc.nextLine();

		String[] a = s.split(" ");
		// System.out.println(Arrays.toString(a));

		for (int j = 0; j < a.length; j++) {
			String str = a[j];
			for (int i = 0; i < s.length(); i++) {
				char ch = s.charAt(i);

				if (ch >= 'a' && ch <= 'z' && i == 0) {
					int n = ch - 32;
					System.out.print((char) n);
				} else
					System.out.print(ch);
			}
		}

	}
}
