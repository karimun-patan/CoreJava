package SuperKeyword;

class Method{
	 int a=10;
	public static void display() {
		System.out.println("Parent static display method");
	}
	private void display1() {
		System.out.println("Parent display");
	}
}

public class MethodOverriding extends Method {
	public static void display() {
		System.out.println("Child static display method");
	}
	private void display1() {
		System.out.println("Child display");
		System.out.println(a);
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MethodOverriding obj=new MethodOverriding();
		obj.display();
		obj.display1();

	}

}
