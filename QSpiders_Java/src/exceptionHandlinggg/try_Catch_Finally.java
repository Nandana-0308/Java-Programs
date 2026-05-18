package exceptionHandlinggg;

public class try_Catch_Finally {
	public static void main(String[] args) {
		System.out.println("Start");
		try {
			System.out.println(5/0);
			System.out.println("From  try ");
		}
		catch(ArithmeticException a) {
			System.out.println("Exception Handled");
		}
		finally {
			int a=5;
			int b=9;
			System.out.println(a+b);
			System.out.println("Finally Block");
		}
		System.out.println("End");
		
//-----------------------------------------------------------2nd try catch finally block-------------------------------------------------------------
		System.out.println();
		System.out.println("Start 2nd ");
		try {
			System.out.println(5/0);
			System.out.println("From  try ");
		}
		catch(NullPointerException a) {
			System.out.println("Exception Handled");
		}
		finally {
			int a=5;
			int b=9;
			System.out.println(a+b);
			System.out.println("Finally Block");
		}
		System.out.println("End  2nd");
		
	}
}
