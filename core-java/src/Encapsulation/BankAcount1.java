package Encapsulation;

public class BankAcount1 {
	
      private String name;
      private int accno;
      private int bal;
      
      public BankAcount1(String name,int accno,int bal) {
    	  this.name=name;
    	  this.accno=accno;
    	  setBal(bal);
      }
      public int getBal() {
    	  return bal;
      }
      public String getName() {
    	  return name;
      }
      public int getaccno() {
    	  return accno;
      }
      
      public void setBal(int bal) {
    	  if(bal>0) {
    		  this.bal=bal;
    	  }
      }

	

}
