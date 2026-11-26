package Constructor;

public class Mobile {
	  int mobileId;
	  String brand;
	  String model;
	  double price;
	  
	  Mobile(){
		  mobileId=1001;
		  brand="samsung";
		  model="Galaxy A35";
		  price=28000.0;
	  }
	  
	 public Mobile(int mobileId,String brand,String model,double price) {
		 this.mobileId=mobileId;
		 this.brand=brand;
		 this.model=model;
		 this.price=price;
	 }
	 public Mobile(Mobile m1) {
		 this.mobileId=m1.mobileId;
		 this.brand=m1.brand;
		 this.model=m1.model;
		 this.price=m1.price;
	 }
	 public void display() {
		 System.out.println("Mobile ID : "+ mobileId);
		 System.out.println("Brand     : "+brand);
		 System.out.println("Model     :"+model);
		 System.out.println("Price     : "+price);
	 }
	 
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		System.out.println("mobile 1(dc)");
		System.out.println("---------------");
		 Mobile m=new Mobile();
		 m.display();
		 System.out.println("mobile 2(pc)");
		 System.out.println("---------------");
		 Mobile m1=new Mobile(1002,"Oneplus","Nord CE 5",24999.0);
		 m1.display();
		 System.out.println("mobile 3(cc)");
		 Mobile m2=new Mobile(m1); 
		 m2.display();
		 System.out.println("=====================================");
		 System.out.println("After Updating the price of Mobile 3");
		 System.out.println("=====================================");
		 System.out.println("mobile 2 details");
		 System.out.println("---------------");
		 m2.display();
		 m2.price=23000.0;
		 m2.display();
		 
		 
		 

	}

}
