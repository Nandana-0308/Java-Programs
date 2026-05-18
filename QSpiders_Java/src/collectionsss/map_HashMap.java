package collectionsss;
import java.util.HashMap;

public class map_HashMap {

	public static void main(String[] args) {
		HashMap h=new HashMap();
		h.put(10,30);  // (key,value)
		h.put("Name1","Hrithika");
		h.put(40,70);
		h.put("Name2","Geo");
		h.put(10, 50);
		System.out.println(h.keySet());
		System.out.println(h.values());
		System.out.println(h);
		h.replace("Name1", "Kavya");
		System.out.println(h.containsKey(11));
		System.out.println(h.containsKey(10));
		System.out.println(h.containsValue("Geo"));
		
		
		

	}

}
