package Nov_2_3_4_2025.Array;

import java.util.Arrays;
import java.util.Scanner;

public class Zigzag_Array_Accessing {

	// first="asfdf"
	// second="1325"
	// a s f d f
	// \/\/\/\/
	// 1 3 2 5

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the first String : ");
		String first = sc.next();

		System.out.print("Enter the Second String : ");
		String second = sc.next();

		char[] a = first.toCharArray();
		char[] b = second.toCharArray();

		char[] c = new char[a.length + b.length];

		int x = 0, y = 0, z = 0;

		while (z < c.length - 1) {
			if (x < a.length) {
				c[z] = a[x];
				z++;
				x++;
			}

			if (y < b.length) {
				c[z] = b[y];
				z++;
				y++;
			}

		}
		System.out.print("The result after zigzag arranging -> " + Arrays.toString(c));

	}

}
