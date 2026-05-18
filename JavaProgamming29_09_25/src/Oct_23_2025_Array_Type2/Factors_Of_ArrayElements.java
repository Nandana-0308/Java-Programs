package Oct_23_2025_Array_Type2;

import java.util.Scanner;

public class Factors_Of_ArrayElements {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Array Size : ");
		int size = sc.nextInt();

		// array creation
		int[] a = new int[size];

		// storing
		System.out.println("Enter the elements : ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}

		// printing
		System.out.println("Factor of array elements : ");
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " -> ");
			for (int j = 1; j <= a[i]; j++) {
				if (a[i] % j == 0)
					System.out.print(j + "  ");
			}
			System.out.println();

		}

	}
}
