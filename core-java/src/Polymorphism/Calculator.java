package Polymorphism;

public class Calculator {
	int a;
	int b;

	public Calculator() {
		System.out.println("calculater open");
	}
	public Calculator(int a,int b) {
		this.a=a;
		this.b=b;
	}
	public void add(int a, int b) {
		System.out.println(a+b);
	}
	public void add(int a,int b,int c) {
		System.out.println(a+b+c);
	}
	public void add(int a,double b) {
		System.out.println(a+b);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Calculator obj=new Calculator();
		obj.add(20,550);
		obj.add(6, 7.98);
		obj.add(2, 4,5);
		
		
		

	}

}
