package Polymorphism;

public class MethodOverloading {

	public int add(int a,int b) {
		return a+b;
	}
	public double add(int a, double b) {
		return a+b;
	}
	public int add(int a,int b,int c) {
		return a+b+c;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MethodOverloading obj=new MethodOverloading();
		System.out.println(obj.add(6, 067));
		System.out.println(obj.add(4, 9.870));
		System.out.println(obj.add(4, 07, 8));

	}

}
