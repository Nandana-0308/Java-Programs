package exceptionHandlinggg;

public class task1 {

	public static void main(String[] args) {
		try
		{
			sub(10,0);
		}
		catch(ArithmeticException a) {
			System.out.println("Handled");
		}
		
	}
	public static void sub(int a, int b) throws  ArithmeticException  {
		System.out.println(a/b);
	}


}
