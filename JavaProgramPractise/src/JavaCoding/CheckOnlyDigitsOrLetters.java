package JavaCoding;

public class CheckOnlyDigitsOrLetters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   String name = "123ABC";
   Boolean isboolean = false;
   for(char ch:name.toCharArray())
   {
	   if(Character.isLetterOrDigit(ch))
	   {
		   isboolean = true;
	   }
	   
	   else
	   {
		    isboolean = false;
	   }
   }
   System.out.println(isboolean);
	}

}
