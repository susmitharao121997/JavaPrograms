package JavaCoding;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class RemoveDuplicateCharactersFromAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "susmithaRao";
		LinkedHashSet<Character> set = new LinkedHashSet<>();
		for(char ch:name.toCharArray())
		{
			set.add(ch);
		}
		StringBuilder builder = new StringBuilder();
		for(char ch: set)
		{
			builder.append(ch);
		}
		System.out.println(builder.toString());
	}

}
