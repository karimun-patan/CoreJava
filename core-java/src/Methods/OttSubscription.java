package Methods;

public class OttSubscription {
	int uid;
	String uname;
	static String pname="Netflix";
	int splan;
	int mprice;
	int mon;
	
	public  OttSubscription(int uid,String uname,int splan,int mprice,int mon) {
		this.uid=uid;
		this.uname=uname;
		this.splan=splan;
		this.mprice=mprice;
		this.mon=mon;
		
	}
	public int subscriptionAmount(int splan) {
		int money=0;
		if(splan==149) {
			money=149;
		}else if(splan==199) {
			money=199;
		}else if(splan==499) {
			money=499;
		}else if(splan==649) {
			money=649;
		}else {
			System.out.println("invalid");
		}
		return money;
	}
	
	public double promotionAmount(int splan) {
		double pa=0.0;
		if(splan==149) {
			pa=149*(7/100);
		}else if(splan==199) {
			pa=199*(7/100);
		}else if(splan==499) {
			pa=499*(7/100);
		}else if(splan==649) {
			pa=699*(7/100);
		}
		return pa;
	}
	
	public double gst(int splan) {
	  double ga=0.0;
	  if(splan==149) {
			ga=149*(18/100);
		}else if(splan==199) {
			ga=199*(18/100);
		}else if(splan==499) {
			ga=499*(18/100);
		}else if(splan==649) {
			ga=699*(18/100);
		}
	  return ga;
	  
	}
	public void display() {
		System.out.println("USER ID :"+uid);
		System.out.println("User Name :"+uname);
		System.out.println("Platform Name :"+pname);
		System.out.println("Subscription Plan :"+splan);
		System.out.println("Monthly price :"+mprice);
		System.out.println("Number of months :"+mon);
		if(mon==12) {
		    int d=12*mprice;
		    double ad=d-d*(20/100);
		    System.out.println("Final Amount :"+(ad-promotionAmount(splan)+gst(splan)));
		}else {
			
	
		double fa=subscriptionAmount(splan)-promotionAmount(splan)+gst(splan);
		System.out.println("Final Amoount"+fa);
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		OttSubscription o1=new OttSubscription(1,"ram",149,149,1);
		OttSubscription o2=new OttSubscription(2,"sai ram",149,149,12);
		o1.display();
		o2.display();
		

	}

}
