package Constructor;

public class Laptop {
	String brand;
	String model;
	double price;
	public Laptop(String brand,String model,double price) {
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	public Laptop(Laptop l1) {
		this.brand=l1.brand;
		this.model=l1.model;
		this.price=l1.price;
	}
	public void display() {
		System.out.println("Brand :"+brand);
		System.out.println("Model : "+model);
		System.out.println("Price :"+price);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Laptop 1");
		Laptop l1=new Laptop("Dell","Inspiron 15",62000);
		l1.display();
		System.out.println("Laptop 2");
		Laptop l2=new Laptop(l1);
		l2.display();

	}

}
