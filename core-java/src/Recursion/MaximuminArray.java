package Recursion;

public class MaximuminArray {
	
	public static int max(int a[],int m,int i) {
		if(i==a.length) {
			return m;
		}
		if(a[i]>m) {
			m=a[i];
		}
		return max(a,m,i+1);
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {4,3,8,0,7,8,10};
		int m=Integer.MIN_VALUE;
		int i=0;
		System.out.println(max(a,m,i));

	}

}
