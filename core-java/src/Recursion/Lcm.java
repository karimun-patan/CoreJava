package Recursion;

import java.util.Scanner;

public class Lcm {
	public static int lcm(int n1,int n2,int i,int lcm) {
		if(n1%n2==0) {
			return lcm*n1;
		}if(n2%n1==0) {
			return lcm* n2;
	    }if(i>n1 || i>n2) {
	    	return lcm*n1*n2;
			
		}
		if(n1%i==0 && n2%i==0) {
			return lcm(n1/i,n2/i,i,lcm*i);
		}
		return lcm(n1,n2,i+1,lcm);
		
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter numbers");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		System.out.println(lcm(n1,n2,2,1));

	}

}
