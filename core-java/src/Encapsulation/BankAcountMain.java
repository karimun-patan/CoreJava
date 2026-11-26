package Encapsulation;

public class BankAcountMain {
public static void main(String[] args) {
	BankAccount obj=new BankAccount();
	obj.setBal(1000);
	System.out.println(obj.getBal());
	obj.withdraw(100);
	System.out.println(obj.getBal());
	
	
}
}
