package Recursion;

public class MinimuminArray {
	
	public static int min(int a[],int m,int i) {
		if(i==a.length) {
			return m;
		}
		if(m>a[i]) {
			m=a[i];
		}
		return min(a,m,i+1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {2,5,6,8,1};
		int m=a[0];
		System.out.println(min(a, m, 1));

	}

}
