package JavaCoding;

public class ReplaceCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  String name = "bAnAna";
  char oldch = 'A';
  char newch = 'a';
  String result = "";
  for(char ch : name.toCharArray())
  {
	  if(ch== oldch)
	  {
		  result = result + newch;
	  }
	  else
	  {
		  result = result + ch;
	  }
  }
  
  System.out.println(result);  
	}

}
