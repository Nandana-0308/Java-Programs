package Oct_23_2025_Array_Type2;

import java.util.Scanner;

public class DynamicReadingData {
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
		System.out.println("Array elements are ");
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + "  ");
		}

	}
}
