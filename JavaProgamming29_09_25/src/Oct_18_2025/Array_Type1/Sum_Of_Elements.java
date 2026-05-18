package Oct_18_2025.Array_Type1;

import java.util.Scanner;

public class Sum_Of_Elements {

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

		// printing sum of elements

		int sum = 0;

		for (int i = 0; i < a.length; i++) {
			sum += a[i];
		}
		System.out.println("Sum of array elements : " + sum);

	}

}
