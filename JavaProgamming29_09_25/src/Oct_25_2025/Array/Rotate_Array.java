package Oct_25_2025.Array;

import java.util.Arrays;
import java.util.Scanner;

public class Rotate_Array {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of array :");
		int size = sc.nextInt();
		int[] a = new int[size];
		System.out.println("Enter the elements in the array ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		System.out.println("Array before rotation \n" + Arrays.toString(a));

//setting a new array copy of first aray
		int b[] = new int[a.length];
		for (int i = 0; i < a.length; i++) {
			b[i] = a[i];
		}

//--------------------------------------------------------------------------------------------

//clock wise rotation
		System.out.println("Clockwise rotaton");
		int temp = b[0];
		for (int i = 0; i < a.length - 1; i++) {
			b[i] = a[i + 1];
		}
		b[b.length - 1] = temp;
		System.out.println(Arrays.toString(b));

//--------------------------------------------------------------------------------------------
		for (int i = 0; i < a.length; i++) {
			b[i] = a[i];
		}
		// System.out.println(Arrays.toString(b));

// Anticlock wise rotation

		System.out.println("Anticlockwise rotaton");
		temp = b[b.length - 1];
		for (int i = b.length - 1; i > 0; i--) {
			b[i] = b[i - 1];
		}
		b[0] = temp;
		System.out.println(Arrays.toString(b));

	}
}
