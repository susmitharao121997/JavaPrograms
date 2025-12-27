package JavaCoding;

public class CountDigitsinaNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num = -897896785;
num = Math.abs(num);
int count = 0;
while(num!=0)
{
  num = num/10;
  count++;
}
System.out.println(count);
	}

}
