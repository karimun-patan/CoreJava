package Constructor;

public class FoodOrder {
	
	int oid;
	String rname;
	String fitem;
	String dadd;
	
	public FoodOrder(int oid,String rname,String fitem,	String dadd) {
		this(oid,rname,fitem);
		this.dadd=dadd;
	}
	public FoodOrder(int oid,String rname,String fitem) {
		this(oid,rname);
		this.fitem=fitem;
		
	}
	public FoodOrder(int oid,String rname) {
		this(oid);
		this.rname=rname;
		
	}
	public FoodOrder(int oid) {
		this.oid=oid;
	}
	public void display() {
		System.out.println("Order ID :"+oid);
		System.out.println("Restarauant   :"+rname);
		System.out.println("Food Item :"+fitem);
		System.out.println("Delivery Address :"+dadd);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FoodOrder f = new FoodOrder(1001, "Paradise", "Chicken Biryani", "Hyderabad");
        f.display();
	}

}
