package Final;

class Parent{
	
	public void display() {
		System.out.println("Hii");
	}
	
}

public class Child extends Parent {
	public void display() {
		System.out.println("Hello");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Parent p=new Child();
		Child c=(Child) p;
		c.display();
		

	}

}
