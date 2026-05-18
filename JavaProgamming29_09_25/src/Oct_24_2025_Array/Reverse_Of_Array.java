package Oct_24_2025_Array;

import java.util.Scanner;

public class Reverse_Of_Array {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}

		System.out.println("Array in reverse order : ");
		for (int i = a.length - 1; i >= 0; i--) {
			System.out.print(a[i] + "  ");
		}
	}
}
