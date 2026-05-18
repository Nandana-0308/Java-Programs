package Oct_27_2025.Array;

import java.util.Scanner;

public class Highest_Sum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		int sum = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {

				if (sum < a[i] + a[j]) {
					sum = a[i] + a[j];
				}
			}
		}
		System.out.println("Highest sum is " + sum);
	}
}
