package JavaCoding;

import java.util.Scanner;

public class UpperOrLowerCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc =new Scanner(System.in);
		String input = sc.nextLine();
		for(char ch: input.toCharArray())
		{
			if(Character.isLowerCase(ch))
			{
				Character uc =  (char) (ch-32);
				System.out.print(uc);
			}
			else if(Character.isUpperCase(ch))
			{
				Character lc =  (char) (ch+32);
				System.out.print(lc);
			}
		}
	}
}