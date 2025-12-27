package JavaCoding;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CountDuplicateOccurencesInanArray {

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
        	if(entry.getValue()>1)
        	{
        		System.out.println(entry.getKey() + "----->>> " + entry.getValue());
        	}
        }
        int duplicatecount = 0;
        for(int value: map.values())
        {
        	if(value>1)
        	{
        	duplicatecount++;
        	}
        }
        System.out.println("Duplicate Count is " + duplicatecount);

	}

}
