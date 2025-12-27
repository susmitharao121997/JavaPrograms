package JavaCoding;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "swiss";
HashMap<Character, Integer> freqMap = new LinkedHashMap<Character, Integer>();
for(char ch: name.toCharArray())
{
	freqMap.put(ch, freqMap.getOrDefault(ch,0)+1);
}

for(Map.Entry<Character, Integer> entry: freqMap.entrySet())
{
	if(entry.getValue()==1)
	{
		System.out.println(entry.getKey());
		break;
	}
}
	}
}