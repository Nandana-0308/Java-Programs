package Oct_24_2025_Array;

import java.util.Scanner;

public class Reverse_Each_Element_In_Array {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}

		System.out.println("Array after reversing each element in the array ");
		// reversing the elements

		for (int i = 0; i < a.length; i++) {
			int n = a[i];

			// for reversing the elements
			int rev = 0;
			while (n > 0) {
				int rem = n % 10;
				rev = (rev * 10) + rem;
				n /= 10;
			}
			a[i] = rev;
			System.out.print(rev + " ");

		}

	}

}
