package Conditional_Statements;
import java.util.Scanner;
public class largest2 {
	 public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter first number : ");
		 int a=sc.nextInt();
		 System.out.println("Enter secont number : ");
		 int b=sc.nextInt();
		 
		 if(a>b) {
			 System.out.println(a + "is larger than" + b);
		 }
		 else {
			 System.out.println(b + "larger than " + b);
		 }
		 
	 }
}
