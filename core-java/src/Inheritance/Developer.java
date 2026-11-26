package Inheritance;

public class Developer extends Employee {
	
	public void writingCode() {
		System.out.println("start code writing");
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp1=new Employee();
		Developer dev1=new Developer();
		dev1.empId=102;
		dev1.empName="sam";
		dev1.sal=30000;
		dev1.empDetails();
		dev1.writingCode();
		System.out.println();
		
		emp1.empId=101;
		emp1.empName="rakesh";
		emp1.sal=20000;
		emp1.empDetails();
		//getClass()
		System.out.println(emp1.getClass().getSimpleName());
		
		

	}

}
