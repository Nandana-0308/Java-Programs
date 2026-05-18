
package collectionsss;

import java.util.ArrayList;

public class arrayList_Example {

	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		System.out.println("Array list 1 before adding elements :  " + a);
		a.add(100);
		a.add("Haii");
		a.add(2.5);
		a.add(true);
		a.add('a');
		a.add("kii");// it will add in the end of list
		a.add(3, "Helloooi"); // it will just adding the element in the 3rd position
		a.set(0, 3002); // replace the element in the 0th position , ie 100 will be change into 3002
		System.out.println("Array List 1 after adding elements : " + a);
		System.out.println();

		ArrayList b = new ArrayList();
		System.out.println("Array list 2 before adding elements :  " + b);
		b.add(44.789);
		b.add("HELLO");
		b.add(4);
		b.add(3445);
		b.add(3, a); // the array list 'a' will be inserted in the 3rd position of the array list 'b'
		System.out.println("" + b);

		System.out.println("Array List 2 after adding elements : " + b);
		// b.remove(a);
		System.out.println();

		b.addAll(a);
		System.out.println("The Array list after Joining the 2 array lists : " + b);
		System.out.println();

		a.remove(1); // remove the 1 st index element from joined arraylist
		System.out.println("Array list after removing element in the 1st position : " + a);
		b.removeAll(a);

	}

}
