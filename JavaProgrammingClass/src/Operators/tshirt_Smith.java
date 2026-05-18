//Logical Operator sci=enario based  question

package Operators;
import java.util.Scanner;

public class tshirt_Smith {
	
	public static void main(String[] args) {
		char size = 'L';
		int price = 770;
		String color="black";
		if(size=='s' && price<=1000) {
			System.out.println("This is Small Size and priceis under 1000 ");
		}
		else {
			System.out.println("This is not Small Size or price is not under 1000 ");
		}
		
		if(color.equals("red")||color.equals("black")){
			System.out.println("The red color is available");
		}
		
		
		
	}
}
