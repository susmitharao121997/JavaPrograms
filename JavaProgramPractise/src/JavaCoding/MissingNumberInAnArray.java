package JavaCoding;

public class MissingNumberInAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr = {1,2,4,5};
int n = arr.length+1;
int expectedsum = n*(n+1)/2;
int actualsum = 0;
for(int num: arr)
{
	actualsum = actualsum+num;
}
int missingnumber = expectedsum - actualsum;
System.out.println(missingnumber);
	}

}
