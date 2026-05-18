package collectionsss;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class arrayList_ListIterator {
	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(10);
		a.add(30);
		a.add("Hai");
		a.add('k');
		a.add(15); 
		
		int keyElement=30;
		
		ListIterator a1=a.listIterator();
		
		System.out.println("The elements in order : ");
		while(a1.hasNext()) {
			System.out.println(a1.next()+",");
		}
		
		System.out.println();
		System.out.println("The elements in reverse order : ");
		while(a1.hasPrevious()) {
			System.out.println(a1.previous()+",");
		}
		

		
	}
}
