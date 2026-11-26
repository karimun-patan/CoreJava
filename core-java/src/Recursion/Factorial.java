package Recursion;

public class Factorial {
	int f=1;
      public int  Fact(int n) {
    	  if(n<=1) {
    		  return 1;  
    	  }
    	return n*Fact(n-1);
      }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Factorial obj=new Factorial();
		System.out.println(obj.Fact(5));

	}

}
