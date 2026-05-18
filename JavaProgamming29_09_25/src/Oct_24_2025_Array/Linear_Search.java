package Oct_24_2025_Array;

import java.util.Scanner;

public class Linear_Search {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int a[] = { 23, 45, 78, 21, 35, 7, 655, 21, 67, 9, 0 };
		boolean flag = false;
		System.out.println("Enter the element to search : ");
		int ele = sc.nextInt();

		for (int i = 0; i < a.length; i++) {
			if (a[i] == ele) {
				flag = true;
				break;
			}
		}

		if (flag == true)
			System.out.println("Element is present");
		else
			System.out.println("ELement not found");
	}
}
