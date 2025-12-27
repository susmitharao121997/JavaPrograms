package JavaCoding;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class FindcommonelementsintwoarraysusingHashSet {

	public static void main(String[] args) {
String[] arr1 = {"apple","mangoe","banana","grapes"};
String[] arr2 = {"apple","strawberry","banana","kiwi"};
HashSet<String> set1 = new LinkedHashSet<>();
HashSet<String> set2 = new LinkedHashSet<>();
for(String fruit: arr1)
{
	set1.add(fruit);
}
for(String fruit: arr2)
{
	if(set1.contains(fruit))
	{
		set2.add(fruit);
	}
}
System.out.println(set2);
}
}