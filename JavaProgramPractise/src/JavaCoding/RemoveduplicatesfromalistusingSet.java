package JavaCoding;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;

public class RemoveduplicatesfromalistusingSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*List<String> list = new ArrayList<>();
list.add("apple");
list.add("mangoes");
list.add("bananas");
list.add("apple");*/
List<String> list = new ArrayList<>(List.of("apple","apple","bananas","mangoes"));
System.out.println(list);
HashSet<String> set = new LinkedHashSet<>(list);
System.out.println(set);
	}

}
