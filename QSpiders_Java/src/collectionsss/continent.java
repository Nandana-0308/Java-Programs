package collectionsss;

import java.util.ArrayList;

public class continent {
	public static void main(String[] args) {
		ArrayList<String> continents = new ArrayList<>();
		continents.add("Asia");
		continents.add("Europe");
		continents.add("Africa");
		continents.add("Antartica");
		continents.add("Australia");
		continents.add("North America");
		continents.add("South America");
		
		
		//for each
		for(String s:continents) {
			System.out.println(s);
		}
		
		
		
	}
}
