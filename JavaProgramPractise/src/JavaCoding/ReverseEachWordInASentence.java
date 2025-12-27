package JavaCoding;

public class ReverseEachWordInASentence {

	private static final boolean String = false;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String sentence = "Java is a Programming language";
String[] words = sentence.split(" ");
String result = "";
for(String word: words)
{
	String reverse = "";
	for(int i=word.length()-1;i>=0;i--)
	{
		reverse = reverse+word.charAt(i);
	}
	result = result + reverse + " ";
}

System.out.println(result);
	}

}
