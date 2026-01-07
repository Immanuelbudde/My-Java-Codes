package comtraverse;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class IteratorExample {
	public static void main(String[] args) {
		String names []  = {"Sanaka Varshith","Budde Kesava","Bekkam Immu",
				"Gundolu Junnu","Peruvemula Uma","Uppalapathi Gowtham"};
		
		List<String> list = Arrays.asList(names);
		
		//System.out.println(list);
		
		Iterator<String> it = list.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next().toUpperCase());
		}

	}

}
