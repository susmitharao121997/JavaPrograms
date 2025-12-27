package JavaCoding;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class UniqueElementsInAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1,2,3,4,5,6,6,6,7,7,8,8,9,9,10};	
        HashMap<Integer, Integer> map = new LinkedHashMap<>();
        for(int num: arr)
        {
        map.put(num, map.getOrDefault(num,0)+1);
        }
        for(Map.Entry<Integer, Integer> entry: map.entrySet())
        {
        	if(entry.getValue()==1)
        	{
        		System.out.print(entry.getKey() + " ");
        	}
        }
	}

}
