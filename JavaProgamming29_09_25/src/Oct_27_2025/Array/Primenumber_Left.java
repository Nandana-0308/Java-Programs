package Oct_27_2025.Array;

import java.util.Arrays;
import java.util.Scanner;

public class Primenumber_Left {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}

		int[] b = new int[size];
		int start = 0, end = size - 1, count = 0;

		for (int i = 0; i < size; i++) {
			for (int j = 1; j <= a[i]; j++) {
				if (a[i] % j == 0) {
					count++;
				}

			}
			if (count == 2) {
				b[start] = a[i];
				start++;
			} else {
				b[end] = a[i];
				end--;
			}
			count = 0;
		}
		System.out.println("The array after arranging " + Arrays.toString(b));

	}
}
