package Constructor;

public class Patient {
	int pid;
	String pname;
	String disease;
	int bill;
	
public Patient(int pid) {
	this.pid=pid;
}
public Patient(int pid,String pname,String disease,int bill) {
	this(pid,pname,disease);
	this.bill=bill;	
}
public Patient(int pid, String pname,String disease){
	this(pid,pname);
	this.disease=disease;
	
}
public Patient(int pid,String pname) {
	this(pid);
	this.pname=pname;
}
public void display() {
	System.out.println("Patient Id :"+pid);
	System.out.println("Patient Name:"+pname);
	System.out.println("Disease"+disease);
	System.out.println("Bill Amount"+bill);
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Patient Registration started ");
		Patient p=new Patient(1,"ram","fever",2000);
		p.display();

	}

}
