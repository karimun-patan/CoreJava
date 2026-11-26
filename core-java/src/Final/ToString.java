package Final;

class Student{
	int sid;
	String sname;
	
	//public Student(int sid,String sname) {
	//	this.sid=sid;
		//this.sname=sname;
	//}
	
	public String toString() {
		return "Student Id:"+sid+" \nStudent Name:"+sname;
	}
	
	
	
}

public class ToString extends Student{
	
	
	 public String toString() { return "Student Id: " +100 +"Student sname"+sname;
	 
	 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s1=new Student();
		ToString s2=new ToString();
		System.out.println(s2);
		System.out.println(10+20+"ram");
		System.out.println("jaya"+'A');
		System.out.println(10+'b');//primitive data type values ayite addition operation  

	}

}
