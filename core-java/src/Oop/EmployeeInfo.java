package Oop;

public class EmployeeInfo {
	int empId;
    String empname;
    int salary;
	
	static String companyName = "ABC Technologies";
	static {
		System.out.println("Company Information Loaded");
	}
	{
		System.out.println("Employee Object Created");
	
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EmployeeInfo obj1=new EmployeeInfo();
		EmployeeInfo obj2=new EmployeeInfo();
		EmployeeInfo obj3=new EmployeeInfo();
		System.out.println("Company : ABC Technologies");
		System.out.println("Employee 1");
		obj1.empId=101;
		obj1.empname="Rahul";
		obj1.salary=45000;
		System.out.println("ID :"+ obj1.empId);
		System.out.println("Name :"+obj1.empname);
		System.out.println("Salary :"+ obj1.salary);
		System.out.println("Employee 2");
		obj2.empId=102;
		obj2.empname="sneha";
		obj2.salary=52000;
		System.out.println("ID :"+ obj2.empId);
		System.out.println("Name :"+obj2.empname);
		System.out.println("Salary :"+ obj2.salary);
		System.out.println("Employee 3");
		obj3.empId=103;
		obj3.empname="Arjun";
		obj3.salary=60000;
		System.out.println("ID :"+ obj3.empId);
		System.out.println("Name :"+obj3.empname);
		System.out.println("Salary :"+ obj3.salary);
		
		
		

	}

}
