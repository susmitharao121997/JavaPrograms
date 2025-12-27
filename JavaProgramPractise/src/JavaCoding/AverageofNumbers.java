package JavaCoding;

public class AverageofNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr = {1,2,3,4,5};
int sum = 0;
for(int num: arr)
{
	sum = sum+num;
}
double average = (double) sum/arr.length;
System.out.println(average);
	}
}
