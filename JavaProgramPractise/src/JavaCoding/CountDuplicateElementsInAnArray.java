package JavaCoding;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class CountDuplicateElementsInAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr = {1,2,3,4,5,6,6,6,7,7,8,8,9,9,10};
HashSet<Integer> set = new LinkedHashSet<>();
HashSet<Integer> duplicates = new LinkedHashSet<>();
for(int num:arr)
{
	if(!set.add(num))
	{
		duplicates.add(num);
	}
}
System.out.println(duplicates);
System.out.println(duplicates.size());
	}

}
