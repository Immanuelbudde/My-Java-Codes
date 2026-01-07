package comtraverse;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorExample {
	public static void main(String[] args) {
		String names []  = {"Sanaka Varshith","Budde Kesava","Bekkam Immu",
				"Gundolu Junnu","Peruvemula Uma","Uppalapathi Gowtham"};
		
		List<String> list = Arrays.asList(names);
		
		//System.out.println(list);
		
		ListIterator<String> it = list.listIterator();
		
		while(it.hasNext()) {
			System.out.println(it.next().toUpperCase());
		}
		
		System.out.println("===================");
		
		while(it.hasPrevious()) {
			System.out.println(it.previous().toUpperCase());
		}

	}

}
