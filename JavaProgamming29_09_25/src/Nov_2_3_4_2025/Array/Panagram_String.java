package Nov_2_3_4_2025.Array;

import java.util.Arrays;
import java.util.Scanner;

public class Panagram_String {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the first string : ");
		String s = sc.nextLine();

		char[] a = s.toLowerCase().toCharArray(); // changing to lowercase and to a character array

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					a[j] = Character.MAX_VALUE; // garbage value --->if the repeating letters will come it will not
												// consider it ... duplicated avoided by setting a a special charcter
					System.out.println(a[j]);
				}
			}
		}
		System.out.println(Arrays.toString(a));
		int count = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] >= 'a' && a[i] <= 'z')
				count++;
		}
		if (count == 26)
			System.out.println("This is Pangram");
		else
			System.out.println("This is not Pangram");

	}// not complete
}
