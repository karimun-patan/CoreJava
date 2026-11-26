package Recursion;

public class Gcd {
	
	
	public static int gcd(int n1,int n2,int i,int gc) {
		if(i>n1|| i>n2) {
			return gc;
		}
		if(n1%i==0 && n2%i==0) {
			gc=i;
		}
		return gcd(n1,n2,i+1,gc);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n1=6,n2=90;
		System.out.println(gcd(n1,n2,1,1));

	}

}
