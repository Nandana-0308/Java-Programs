package collectionsss;

import java.util.ArrayList;
import java.util.Iterator;

public class arrayList_iterator {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();

		a.add(10);
		a.add(30);
		a.add("Hai");
		a.add('k');
		a.add(15); // int, char are automatically converted to their wrapper classes (Integer,
					// Character) due to autoboxing.

		Iterator a1 = a.iterator();
		System.out.println(a1.next()); // Each call to next() gives the next element in the ArrayList.
		System.out.println(a1.next());
		System.out.println(a1.next());
		System.out.println(a1.next());
		System.out.println(a1.next());
		// System.out.println(a1.next()); //6th call (System.out.println(a1.next());)
		// will throw a NoSuchElementException, because there’s no 6th element.

		// --------------------------------------------------------------------------------------------------------------------------------
		ArrayList<String> b = new ArrayList<>(); // generic arraylist -string type
		b.add("Sunflower");
		b.add("Rose");
		b.add("Jasmine");
		b.add("Lotus");
		Iterator b1 = b.iterator();
		System.out.println();
		while (b1.hasNext()) {
			System.out.println(b1.next());
		}
	}

}
