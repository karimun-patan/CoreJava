package Inheritance;

class Payment{
	
	public void processPayment(double amount) {
		System.out.println("Processing amount:"+amount);
	}
	
}

class UPIPayment extends Payment{
	public void processPayment(double amount) {
		System.out.println("Processing UPI Payment amount :"+amount);
	
}
}
class CreditCardPayment extends Payment{
	public void processPayment(double amount) {
		System.out.println("Processing Credi card Payment amount :"+amount);
}
	
}

public class NetBankingPayment extends Payment {
	public void processPayment(double amount) {
		System.out.println("Processing Net Banking amount :"+amount);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Payment p=new UPIPayment();
		p.processPayment(5000);
		Payment p1=new CreditCardPayment();
		p1.processPayment(5000);
		Payment p2=new NetBankingPayment();
		p2.processPayment(5000);



	}

}
