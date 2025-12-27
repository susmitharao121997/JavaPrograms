package JavaCoding;

public class SecondLargestElementInAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr = {1,2,3,4,5};
int largest = Integer.MIN_VALUE;
int secondlargest = Integer.MAX_VALUE;
for(int i=0;i<arr.length;i++)
{
	if(arr[i]>largest)
	{
		secondlargest = largest;
		largest = arr[i];
	}
	else if(arr[i]>secondlargest && arr[i]!=largest)
	{
		secondlargest = arr[i];
	}
}
System.out.println(secondlargest);
	}

}
