package JavaCoding;

import java.util.Arrays;

public class Anagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String name1 = "ASMI";
String name2 = "SAMI";
char[] ch1 = name1.toCharArray();
char[] ch2 = name2.toCharArray();
Arrays.sort(ch1);
Arrays.sort(ch2);
System.out.println(Arrays.equals(ch1, ch2));
	}

}
