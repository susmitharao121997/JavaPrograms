package JavaCoding;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Countfrequencyofwords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
HashMap<String, Integer> freqMap = new LinkedHashMap<>();
String sentence = "Im am good, Im am fine!";
sentence = sentence.replaceAll("[^a-zA-Z ]", "");
String[] words = sentence.split(" ");
for(String word: words)
{
	freqMap.put(word, freqMap.getOrDefault(word,0)+1);
}
for(Map.Entry<String, Integer> entry: freqMap.entrySet())
{
	System.out.println(entry.getKey() + "--->" + entry.getValue());
}
}
}