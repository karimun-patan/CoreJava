package Constructor;

public class Student {
	int sid;
	String sname;
	double marks;
	static String institute="codegnan";
	
	public Student(int sid, String sname, double marks) {
		this.sid=sid;
		this.sname=sname;
		this.marks=marks;
	}
	public void display() {
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(marks);
		System.out.println(institute);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student s=new Student(1,"ram",90);
		s.display();
		

	}

}
