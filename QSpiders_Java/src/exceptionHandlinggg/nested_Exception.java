package exceptionHandlinggg;

public class nested_Exception {

	public static void main(String[] args) {
		try {
			System.out.println("Inside first try");
			try {
				System.out.println(22/0);
			}
			catch(NullPointerException a) {
				System.out.println("1st catch in the nested exception Handler");
			}
			catch(RuntimeException a) {
				System.out.println("2nd catch in the nested exception Handler");
			}
			finally {
				System.out.println("Nested Finally");
			}
		}
		catch(RuntimeException a){
			System.out.println("Catch block outof nested exception handler");
		}
		finally {
			System.out.println("Outermost FInally block ");
		}

	}

}
