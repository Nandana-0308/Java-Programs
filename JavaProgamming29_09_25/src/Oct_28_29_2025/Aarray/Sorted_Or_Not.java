package Oct_28_29_2025.Aarray;

import java.util.Scanner;

public class Sorted_Or_Not {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}

		int flag = 0;
		for (int i = 0; i < size; i++) {
			if (a[i] < a[i + 1])
				flag = 1;
			else {
				flag = 0;
				break;
			}
		}
		if (flag == 1)
			System.out.println("Array is sorted ");
		else
			System.out.println("Array is not sorted ");
	}
}
