package Methods;

public class Employee {
	
	int empid;
	String empname;
	double salary;
	
	public double annual(double salary) {
		return salary*12;
	}
	public static String company() {
        String com="Wipro";
        return com;
	}
	public void display() {
		System.out.println("Employee id: "+empid);
		System.out.println("Employee name: "+empname);
		System.out.println("comapny nmae:"+company());
		System.out.println("salary :"+salary);
		System.out.println("Annual salary :" + annual(salary));
		
		
	}
	public Employee(int empid,String empname,double salary) {
		this.empid=empid;
		this.empname=empname;
		this.salary=salary;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Employee obj=new Employee(1,"ram",20000);
		Employee obj1=new Employee(2,"sita",20000);
		Employee obj2=new Employee(3,"sai ram",30000);
		obj.display();
		System.out.println();
		obj1.display();
		System.out.println();
		obj2.display();
		
		
		

	}

}
