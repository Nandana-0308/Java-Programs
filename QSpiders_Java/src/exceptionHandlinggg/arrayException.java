package exceptionHandlinggg;

public class arrayException {
	public static void main(String[] args) {
		int a[]= {3,4,5};
		try{
			System.out.println(a[0]);
			System.out.println(a[1]);
			System.out.println(a[2]);
			System.out.println(a[3]);
		}
		catch(ArithmeticException n) {
			System.out.println("This is arithmetic exception ");
		}
		catch(Exception n) {
			System.out.println("a[3] is not possible because the index start from 0 to 2");
		}
	}
}
