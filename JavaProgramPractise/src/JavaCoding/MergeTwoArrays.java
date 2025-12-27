package JavaCoding;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] arr1 = {1,2,3,3,4};
int[] arr2 = {5,6,7,7,8};
/*int[] merged = new int[arr1.length+arr2.length];
for(int i=0;i<arr1.length;i++)
{
	merged[i]= arr1[i];
}
for(int i=0;i<arr2.length;i++)
{
	merged[arr1.length+i] = arr2[i];
}
System.out.println(Arrays.toString(merged));*/
int[] merged = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2)).distinct().toArray();
System.out.println(Arrays.toString(merged));
	}

}
