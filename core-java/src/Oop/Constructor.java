package Oop;

public class Constructor {
	
	int empid;
	String empname;
	int salary;
	static {
		System.out.println("Company Information Loaded");
	}
	{
		System.out.println("Employee Object Created");
	}
	Constructor(int id,String name, int sal){
		empid=id;
		empname=name;
		salary=sal;
		
	}
	void display(int member) {
		System.out.println("Member"+member);
		System.out.println("Emp id:"+empid);
		System.out.println("empname:"+empname);
		System.out.println("salary:"+salary);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Constructor obj1=new Constructor(101,"karimun",20000);
		Constructor obj2=new Constructor(102,"kari",30000);
		Constructor obj3=new Constructor(103,"sabiha",40000);
		obj1.display(1);
		obj2.display(2);
		obj3.display(3);
		
		
		
		

	}

}
