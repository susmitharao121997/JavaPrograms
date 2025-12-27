package JavaCoding;

public class FactorialRecursive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		System.out.println(factorial(n));
//int result = factorial(n);
//System.out.println(result);
	}

	public static int factorial(int n) {
		if (n <= 0) {
			return 1;
		}
		return n * factorial(n - 1);
	}
}