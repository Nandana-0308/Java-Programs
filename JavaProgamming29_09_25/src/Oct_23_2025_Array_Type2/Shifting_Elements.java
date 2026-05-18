package Oct_23_2025_Array_Type2;

import java.util.Arrays;
import java.util.Scanner;

public class Shifting_Elements {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Array Size : ");
		int size = sc.nextInt();

		// array creation
		int[] a = new int[size]; // for initially ineserting elements
		int[] b = new int[size]; // for output

		// storing
		System.out.println("Enter the elements : ");

		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		} // 3 5 0 0 3 0 1

		// printing
		System.out.println("Array elements are ");
		System.out.println(Arrays.toString(a)); // [3,5,0,0,3,0,1] converting the array into string

		int j = 0; // for output array
		for (int i = 0; i < a.length; i++) { // loop for all 0
			if (a[i] == 0) {
				b[j] = a[i];
				j++;
			}
		}

		for (int i = 0; i < a.length; i++) {
			if (a[i] != 0) {
				b[j] = a[i];
				j++;
			}
		}

		System.out.println("--------------------------------------------------------------");
		System.out.println("Elements after shifting :" + Arrays.toString(b));

	}
}
