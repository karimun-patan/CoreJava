package Final;

class Parent1{
	
}

public class InstanceOf extends Parent1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Parent1 p=new Parent1();
		InstanceOf c=new InstanceOf();
		Parent1 p1= new InstanceOf();
		InstanceOf c1=(InstanceOf)new InstanceOf();
		System.out.println(c instanceof Object);
		System.out.println(c instanceof Parent1);
		System.out.println(p instanceof  InstanceOf);
		System.out.println(p instanceof Parent1 );
		System.out.println(p1 instanceof InstanceOf);
		System.out.println(p1 instanceof Parent1);
		System.out.println(c1 instanceof InstanceOf);
		System.out.println(c1 instanceof Parent1);

	}

}
