package exceptionHandlinggg;

public class try_multiCatch {
	public static void main(String[] args) {
		System.out.println("start");
		
		try {
			System.out.println(10/0);
			System.out.println("Hai");
			System.out.println();
		}
		catch(NullPointerException a) {
			System.out.println("1st catch");
		}
		catch(ArithmeticException a) {
			System.out.println("2nd catch");
		}
		catch(Exception a) {           //if the exception is not properly mentioned the the parent "Exception" will be handle this   
			System.out.println("#rd catch");
		}System.out.println("end");
		
		
	}
}