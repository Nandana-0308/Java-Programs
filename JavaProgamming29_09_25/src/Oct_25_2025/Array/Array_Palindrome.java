package Oct_25_2025.Array;

import java.util.Arrays;
import java.util.Scanner;

public class Array_Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
//---------------------------------------------------------------------------------------------------------------
		// checking it is palindrome

//		boolean set = false;
//		for (int start = 0, end = a.length - 1; start < a.length / 2 && end >= start; start++, end--) {
//			// if we use the start<end condition , after the middle the pointers will cross
//			// each other , and recheck the values
//
//			if (a[start] == a[end])
//				set = true;
//			else {
//				set = false;
//				break;
//			}
//		}
//		if (set == true)
//			System.out.println("The array is palindrome ");
//		else
//			System.out.println("The array is not palindrome ");
//	
//---------------------------------------------------------------------------------------------------------------
		System.out.println(Arrays.toString(a));

		// by storing the reverse in another array

		int b[] = new int[size];
		for (int i = a.length - 1, j = 0; i >= 0; i--, j++) {
			b[j] = a[i];
		}

		System.out.println(Arrays.toString(b));

		if (Arrays.equals(a, b))
			System.out.println("This array is palindrome array");
		else
			System.out.println("The array is not palindrome array");

	}
}
