package Nov_2_3_4_2025.Array;

import java.util.Scanner;

public class Occurence_Of_Each_Character {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the first string : ");
		String s = sc.nextLine();

		String[] a = s.split(" ");

		for (int i = 0; i < a.length; i++) {
			int count = 1;
			for (int j = i + 1; j < a.length; j++) {
				if (a[i].equals(a[j])) {
					count++;
					a[j] = "";
				}
			}
			if (a[i] != "") {
				System.out.println(a[i] + " -> " + count);
			}
		}

	}

}
