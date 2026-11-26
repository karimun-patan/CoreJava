package Polymorphism;

public class MovieTicket {
	
	
	public int bookTicket(int tickets) {
		return 200*tickets;
	}
	public int bookTicket(int tickets,boolean isPremium) {
		if(isPremium==true) {
			return 350*tickets;
		}
		return 200*tickets;
	}
	int total;
	public double bookTicket(int tickets,boolean isPremium,double discount) {
		if(isPremium==true) {
			total=350*tickets;
			return total-(total*discount);
		}
		total=200*tickets;
		return total-(total*discount); 
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MovieTicket obj=new MovieTicket();
		System.out.println(obj.bookTicket(2,true,0.05));
		System.out.println(obj.bookTicket(4,false));

	}

}
