package Oct_23_2025_Array_Type2;

import java.util.Scanner;

public class Prime_Elements_In_Array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Array Size : ");
		int size = sc.nextInt();

		// array creation
		int[] a = new int[size];

		// storing
		System.out.println("Enter the numbers : ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}

		// printing
		System.out.println("Array Prime elements are ");
		for (int i = 0; i < a.length; i++) {
			// checking array elements are prime
			int n = a[i];
			// checking n is prime

			int c = 0;
			for (int j = 1; j <= n; j++) {
				if (n % j == 0)
					c++;
			}

			if (c == 2)
				System.out.print(a[i] + "  ");
		}

	}

}