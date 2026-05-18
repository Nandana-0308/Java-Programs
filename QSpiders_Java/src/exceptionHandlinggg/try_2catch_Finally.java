package exceptionHandlinggg;

public class try_2catch_Finally {

	public static void main(String[] args) {
		System.out.println("Start");
		try {
			System.out.println(45/0);
			System.out.println("From try");
		}
		catch(NullPointerException a) {
			System.out.println("From 1st catch");
		}
		catch(RuntimeException a) {
			System.out.println("From 1st catch");
		}
		finally {
			System.out.println("From Finally");
		}
		System.out.println("Endd");

	}

}
