package JavaCoding;

public class PrimeNumber1to100 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
for(int n=1;n<=100;n++)
{
	if(isPrime(n))
	{
	System.out.print(n+ " ");
	}
}
	}
public static boolean isPrime(int n)
{
	if(n<=1)
	{
		return false;
	}
	else
	{
		for(int i=2;i<=n/2;i++)
		{
			if(n%i == 0)
			{
				return false;
			}
		}
	}
	return true;
}
}