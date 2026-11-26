package Methods;


public class FoodOrder {
	
	int oid;
	String cname;
	String rname;
	String fitem;
	int quantity;
	double price;
	double total;
	
	public FoodOrder(int oid,String cname,String rname,String fitem,int quantity,double price) {
		this.oid=oid;
		this.cname=cname;
		this.rname=rname;
		this.fitem=fitem;
		this.quantity=quantity;
		this.price=price;
	}
	public double bill(int quantity,double price) {
		total=quantity*price;
		return total;
		
	}
	public double discount(double total) {
		double dis=total-(total*0.15);
		
		return dis;
		
	}
	public void display() {
		if(total>1000) {
			System.out.println("Final bill :"+(bill(quantity,price)-discount(total)));
		}else if(total<500) {
			System.out.println("Final bill :"+(bill(quantity,price)+50));
		}else {
			System.out.println("Final bill :"+bill(quantity,price));
		}
	
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FoodOrder f1=new FoodOrder(45,"ram","Universal","Biryani",1,299.0);
		FoodOrder f2=new FoodOrder(45,"sri ram","Universal","chicken Biryani",4,299.0);
		FoodOrder f3=new FoodOrder(45,"sai ram","Universal","Dum Biryani",6,199.0);
		f1.display();
		f2.display();
		f3.display();

	}

}
