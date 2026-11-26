package Oop;

public class Mobile {
	
	String model;
	int price;
	String color;
	
	static String  brand = "Samsung";
	static {
		System.out.println("Mobile Store Opened");
	}
	{
		System.out.println("Mobile Object Created");
	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Mobile obj1=new Mobile();
		Mobile obj2=new Mobile();
		System.out.println("Mobile 1");
		obj1.model="Galaxy A55";
		obj1.price=35000;
		obj1.color="Black";
		System.out.println("Model :"+obj1.model);
		System.out.println("Price :"+obj1.price);
		System.out.println("color :"+obj1.price);
		System.out.println("Mobile 2");
		obj2.model=" Galaxy S24";
		obj2.price= 75000;
	    obj2.color="Blue";
	    System.out.println("Galaxy S24\r\n"
	    		+ "Price : 75000\r\n"
	    		+ "Color : Blue\r\n"
	    		+ "");

		
		

		
		
		
		
		

	}

}
