
package Oct_24_2025_Array;

import java.util.Arrays;
import java.util.Scanner;

public class Swapping_EndToEnd {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		// swapping end to end
		int end = a.length - 1;

		for (int start = 0; start < a.length / 2; start++) {
			int temp = a[start];
			a[start] = a[end];
			a[end] = temp;
			end--;
		}
//printing the result
		System.out.println("Array after swapping the elements end to end ");
		System.out.println(Arrays.toString(a));
	}

}
