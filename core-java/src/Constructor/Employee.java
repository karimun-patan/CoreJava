package Constructor;

public class Employee {
	int empId;
	String empName;
	String department;
	int salary;
	Employee(int id,String name,String depart,int sal){
		empId=id;
		empName=name;
		department=depart;
		salary=sal;
		
	}
  void display() {
	  System.out.println("Employee ID : "+empId);
	  System.out.println("Name :"+empName);
	  System.out.println("Department :"+department);
	  System.out.println("salary :"+salary);
  }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee obj=new Employee(101,"Ravi","HR",35000);
		obj.display();
		Employee obj2=new Employee(102,"priya","Developer",55000);
		obj2.display();

	}

}
