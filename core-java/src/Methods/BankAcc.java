package Methods;

public class BankAcc {
	
	double bal=1000;
	
	public void welcome() {
		System.out.println("Welcom to bank");
	}
	
	public double checkBalance() {
		System.out.print("Acoount balance is ");
		return bal;
	}
	
	public void deposit(double amt) {
		bal=bal+amt;
		System.out.println("deposit succssfully");
	}
	
	public double withdraw(double amt) {
		bal=bal-amt;
		return bal;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankAcc o=new BankAcc();
		o.welcome();
		System.out.println(o.checkBalance());
		System.out.println(o.withdraw(100));
		o.deposit(100);
		

	}

}
