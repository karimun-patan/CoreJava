package SuperKeyword;
class GrandFather{
	//public GrandFather() {
	//	System.out.println("GrandFather default Constructor");
	//}
	public GrandFather(int b) {
		System.out.println("GrandFather Parameterized constructor");
	}
}

class Parent extends GrandFather{
	static int a=10;
	public Parent() {
		super(10);
		System.out.println("default Parent constructor");
	}
	
	public Parent(int a) {
		super(40);
		System.out.println("parameterized Parent Constructor");
	}
	
}

public class Demo extends Parent {
	
	public Demo() {
		super(30);
		System.out.println("child default constructor");
	}
	public void display() {
		System.out.println(Parent.a);
	}
	public Demo(int a) {
      super(40);
	System.out.println("Parameterized constructor of child");
	}

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//	Demo obj=new Demo(40);
		Demo obj1=new Demo();
	//	obj.display();

	}

}
