package Constructor;

public class Product {
	
	int pid;
	String name;
	double price;
	
	public Product() {
		this(102,"mobile",10000);
		System.out.println("default constructor");
	}
	
	public Product(int pid,String name, double price) {
		this.pid=pid;
		this.name=name;
		this.price=price;
	}
	
	public void display() {
		System.out.println(pid+" "+name+" "+price);
	}
	public Product(Product p1) {
		this.pid=p1.pid;
		this.name=p1.name;
		this.price=p1.price;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Product p1=new Product();
		Product p2=new Product(p1);
		p1.display();
		p2.display();
		Product p3=new Product(101,"laptop",35000);
		p3.display();

	}

}
