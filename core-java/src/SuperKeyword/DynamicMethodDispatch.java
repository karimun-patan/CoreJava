package SuperKeyword;

class Parent1{
	
	public void display() {
		System.out.println("parent display");
	}
	
	public void display1() {
		System.out.println("only parent display1");
	}
}

public class DynamicMethodDispatch extends Parent1{
	
	public void display() {
		System.out.println("child display");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Parent1 obj=new DynamicMethodDispatch();
		obj.display();
		obj.display1();

	}

}
