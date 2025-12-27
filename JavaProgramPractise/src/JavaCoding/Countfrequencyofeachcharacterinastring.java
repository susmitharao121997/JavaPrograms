package JavaCoding;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Countfrequencyofeachcharacterinastring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String name = "swiss";
HashMap<Character, Integer> freqMap = new LinkedHashMap<>();
for(char ch: name.toCharArray())
{
	freqMap.put(ch, freqMap.getOrDefault(ch,0)+1);
}
for(Map.Entry<Character, Integer> entry: freqMap.entrySet())
{
	System.out.println(entry.getKey() + "---->" + entry.getValue());
}
	}

}
