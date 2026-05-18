package Oct_28_29_2025.Aarray;

import java.util.Scanner;

public class Occurence_Of_Numbers_In_Array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}

		for (int i = 0; i < size; i++) {
			int c = 1;

			for (int j = i + 1; j < size; j++) {
				if (a[j] == a[i]) {
					c++;
				}
			}
			System.out.println(a[i] + " -> " + c);
			c = 0;
		}

	}

}
