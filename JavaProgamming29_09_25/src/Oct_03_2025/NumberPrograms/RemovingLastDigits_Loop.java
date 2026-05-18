package Oct_03_2025.NumberPrograms;

import java.util.Scanner;

public class RemovingLastDigits_Loop {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();

		for (int i = num; i > 0; i /= 10) {
			System.out.println(i);
		}

	}

}
