package Operators;

public class unaryOperator {
	public static void main(String[] args) {
		int x1=5;
		int y1=x1++ + x1-- + --x1 - ++x1;
		System.out.println(y1);
		
		int x2=11;
		int y2=--x2 + x2++ + --x2 - --x2 * x2++ -  x2++;
		System.out.println(y2);
	}
	
}
