package Methods;

public class StaticMethod {
	
	int sid;
	String sname;
	double bal=1000;;
	static String iname="codegnana";
	
	public static void display() {
		System.out.println("display");
	}
	
	public void display2() {
		int bal=10;
		System.out.println(this.bal);
		System.out.println(bal);
	}
	
	public static void main(String[] args) {
		
		StaticMethod obj=new StaticMethod();
		obj.display2();
		
	}
}
