package Oct_25_2025.Array;

import java.util.Arrays;
import java.util.Scanner;

public class Merging_Array {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// for 1st array
		System.out.println("Enter the size of array A :");
		int size_A = sc.nextInt();
		int[] a = new int[size_A];
		System.out.println("Enter the elements in the array A ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}

		// for 2nd array
		System.out.println("Enter the size of array B :");
		int size_B = sc.nextInt();
		int[] b = new int[size_B];
		System.out.println("Enter the elements in the array B ");
		for (int i = 0; i < b.length; i++) {
			b[i] = sc.nextInt();
		}

		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));

		// merging

		int[] c = new int[a.length + b.length];
		// adding the 1st array elements in the new array
		int j = 0;
		for (int i = 0; i < a.length; i++) {
			c[j] = a[i];
			j++;
		}

		// adding 2nd array elemnts in the new array
		j = a.length;
		for (int i = 0; i < b.length; i++) {
			c[j] = b[i];
			j++;
		}

		System.out.println("Array after merging \n" + Arrays.toString(c));

	}
}
