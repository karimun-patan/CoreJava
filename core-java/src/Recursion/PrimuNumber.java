package Recursion;

public class PrimuNumber {

	public static String prime(int n,int i) {
		if(n<=1) {
			return "Not Prime";
		}
		if(i==n) {
			return "Prime";
		}
		if(n%i==0) {
			return "Not Prime";
		}
		return prime(n,i+1);
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(prime(7,2));

	}

}
