package collectionsss;

import java.util.ArrayList;

public class arrayList_containss {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();

		a.add(10);
		a.add(30);
		a.add("Hai");
		a.add('k');
		a.add(15);
		int keyElement = 30;

		System.out.println(a.contains(keyElement));
		System.out.println(a.indexOf(keyElement));
		System.out.println(a.get(3));
	}
}
