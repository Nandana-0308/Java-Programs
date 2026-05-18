package collectionsss;
import java.util.ArrayList;
import java.util.Collections;
public class arrayList_sorting {
	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<>();
		a.add(10);
		a.add(30);
		a.add(20);
		a.add(50);
		a.add(40);
		a.add(80);
		System.out.println("ArrayList 1 : " + a);
		Collections.sort(a);
		System.out.println("After sorting in ascending order : " + a);
		Collections.sort(a,Collections.reverseOrder());
		System.out.println("Sorting in descending order using sort() :"+a);
//		Collections.reverse(a);
//		System.out.println("After  sorting descending order : " + a);
		
		System.out.println();
		
		ArrayList<String> a1=new ArrayList<>();
		a1.add("Kivi");
		a1.add("Banana");
		a1.add("Orange");
		a1.add("Apple");
		a1.add("Dragon Fruit");
		System.out.println("ArrayList 2 : " + a1);
		Collections.sort(a1);
		System.out.println("After sorting in ascending order : " + a1);
		Collections.reverse(a1);
		System.out.println("After  sorting decending order : " + a1);
		
	}
}
