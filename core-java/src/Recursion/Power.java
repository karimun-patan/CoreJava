package Recursion;

public class Power {
	
	public static int base(int n,int b) {
		if(b==0) {
			return 1;
		}
		return n*base(n,b-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(base(10,2));

	}

}
