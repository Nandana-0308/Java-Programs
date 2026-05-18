package Oct_08_2025.NumberPrograms;

import java.util.Scanner;

public class Perfect_Number {
	// int n=8 => not perfect square
	// int n=36 => perfect square
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		boolean sr = false;
		for (int i = 1; i <= n / 2; i++) {
			if (i * i == n) {
				sr = true;
			}
		}
		if (sr == true) {
			System.out.println(n + " is Perfect Square");
		} else {
			System.out.println(n + " is not Perfect Square ");
		}

//		int root = 0;
//		for (int i = 1; i <= n / 2; i++) {
//			if (i * i == n) {
//				root++;
//				break;
//			}
//		}
//		if (root == 1)
//			System.out.println("Perfect Square");
//		else
//			System.out.println("Not Perfect Square");

	}
}
