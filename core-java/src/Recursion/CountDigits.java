package Recursion;

public class CountDigits {
	public static int digits(int n) {
	if(n<=0) {
		return 0;
		
	}
	return 1+digits(n/10);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(digits(123));

	}

}
