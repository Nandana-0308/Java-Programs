package collectionsss;

import java.util.ArrayDeque;

public class map_ArrayDeque {

	public static void main(String[] args) {
		ArrayDeque a=new ArrayDeque();
		a.add(10);
		a.add(40);
		a.add(50);
		a.add(80);
		
		a.offer(23);  // another adding method 
		
		a.offerFirst(78);  //add first
		a.offerLast(90);   // add last
		
		System.out.println(a);

		System.out.println(a.getFirst());
		System.out.println(a.getLast());
		

	}

}
