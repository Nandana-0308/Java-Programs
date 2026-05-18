// Variable Shadowing
package polymorphism;

public class demo {
	static int a=10;
	public static void main(String[] args) {
		int a=15;
		System.out.println(a); // 15 ----> variable inside the loocal scope will be printed
		System.out.println(demo.a); // 10 ---> variable inside the class will be printed 
	}
}
