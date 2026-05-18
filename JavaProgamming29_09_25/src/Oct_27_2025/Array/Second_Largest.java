package Oct_27_2025.Array;

import java.util.Scanner;

public class Second_Largest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}

		// 1st largest checking
		int max = a[0];
		for (int i = 1; i < a.length; i++) {
			if (max < a[i])
				max = a[i];
		}

		System.out.println("1st largest element " + max);

		int max2 = a[0];
		for (int i = 1; i < a.length; i++) {
			if (max2 < a[i] && a[i] != max)
				max2 = a[i];
		}
		System.out.println("2nd largest element " + max2);

	}
}
