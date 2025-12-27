package JavaCoding;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class RemoveDuplicateFromAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr = {1,1,2,3,3,4,5,5,6,7,7,8};
HashSet<Integer> set = new LinkedHashSet<Integer>();
for(int num: arr)
{
	set.add(num);
}
System.out.println(set.toString());
	}

}
