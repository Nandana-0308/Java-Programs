package Oct_08_2025.NumberPrograms;

import java.util.Scanner;

public class Higherst_Common_Factor {
	// HCF- Highest Common Factor / GCF- Greatest Common Factor
	// ex: n1=8 n2=12
	// factors of 14 --- 1,2,4,8
	// factor of 10 --- 1,2,3,4,6,12
	// HCS+F(8,12) => 4

	public static void main(String[] args) {

		int temp = 0; // to store the value
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Two Numbers : ");
		int a = sc.nextInt();
		int b = sc.nextInt();

		for (int i = 1; i <= a && i <= b; i++) {
			if (a % i == 0 && b % i == 0) {
				temp = i;
			}
		}
		System.out.println("The HCF of " + a + " , " + b + " is " + temp);

	}

}
