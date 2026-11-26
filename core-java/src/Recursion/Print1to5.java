package Recursion;

public class Print1to5 {
	
	public static void hello(int n) {
		if(n==0) {
			return;
	}
		System.out.println(n);
		hello(n-1);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		hello(5);

	}

}
