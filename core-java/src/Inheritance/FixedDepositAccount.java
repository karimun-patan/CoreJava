package Inheritance;

class BankAccount{
	public double calculateInterest(double amount) {
		return 0.0;
		
	}
	
}
class SavingsAccount extends BankAccount{
   public double calculateInterest(double amount) {
	   return amount*0.04;
	   
		
	}
	
}
class CurrentAccount extends BankAccount{
  public double calculateInterest(double amount) {
	  return amount*0.02;
		
	}
	
}
public class FixedDepositAccount extends BankAccount {
  public double calculateInterest(double amount) {
	  return amount*0.07;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankAccount b[]=new BankAccount[3];
		b[0]=new SavingsAccount();
		b[1]=new CurrentAccount();
		b[2]=new FixedDepositAccount();
		
		double depositAmount=10000.0;
		
		  for (BankAccount account : b) {
	            double interest = account.calculateInterest(depositAmount);
	            System.out.println(account.getClass().getSimpleName() + " Interest" + ": " + interest);
	        }
		
		

	}

}
