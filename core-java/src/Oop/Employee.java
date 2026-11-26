package Oop;

public class Employee {
	
	int eid;
	String ename;
	static String deptname;
	
	static {
		deptname="java";
		System.out.println("static block is executed");
	}
	{
		System.out.println("instance block is executed");
		System.out.println("employee registration started");
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee e=new Employee();
		e.eid=101;
		e.ename="kari";
		System.out.println(e.eid+" "+e.ename+" "+deptname);
		Employee e1=new Employee();
		Employee e3=e;
		e3.eid=102;
		System.out.println(e.eid);
		System.out.println(e3.eid);
		

	}

}
