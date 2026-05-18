//even or odd

package Conditional_Statements;
import java.util.Scanner;
public class evenOdd {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number : ");
		int a=sc.nextInt();
		if(a%2==0) {
			System.out.println(a+" is a even number");
		}
		else {
			System.out.println(a+" is odd number");
		}
	}
}
