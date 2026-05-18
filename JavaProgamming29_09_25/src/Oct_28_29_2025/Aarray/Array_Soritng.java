package Oct_28_29_2025.Aarray;

import java.util.Arrays;
import java.util.Scanner;

public class Array_Soritng {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		// sorting-ascending
		for (int i = 0; i < size; i++) {
			for (int j = i + 1; j < size; j++) {
				if (a[i] > a[j]) {
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
				System.out.println(Arrays.toString(a));
			}
			System.out.println("\n\n" + Arrays.toString(a));

		}
		System.out.println("After sorting in acending order " + Arrays.toString(a));

	}
}
