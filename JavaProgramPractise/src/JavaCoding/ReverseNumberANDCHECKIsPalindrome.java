package JavaCoding;

public class ReverseNumberANDCHECKIsPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num = 12345;
int originalnumber = num;
int rev = 0;
while(num!=0)
{
	int digit = num%10;
	rev = rev*10 + digit;
	num = num/10;
}
System.out.println(rev);
if(originalnumber == rev)
{
	System.out.println("number ispalindrome");
}
else
{
	System.out.println("number is not palindrome");
}
	}

}