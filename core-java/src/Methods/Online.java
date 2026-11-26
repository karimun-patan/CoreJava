package Methods;

import java.util.Scanner;

public class Online {
	String name1,name2,name3,name4,name5;
	int p1,p2,p3,p4,p5;
	double bill;
	
	public double cbill(int c1,int q1) {
	switch(c1) {
	case 1:
		bill=399*q1;
		break;
	case 2:
		bill=199*q1;
        break;
	case 3:
		bill=499*q1;
        break;
	case 4:
		bill=200*q1;
        break;
	case 5:
		bill=250*q1;
        break;
		
	}
	return bill;
	}
	public double discount(double bill) {
		double d=bill*0.10;
		return d;
	}
	
	public void print() {
		if(bill>1000) {
			System.out.println("Final Bill :"+(bill-discount(bill)));
		}else {
		System.out.println("Final Bill :"+bill);
		}
	}
	
	
	
	
	public Online(String name1,int p1,String name2,int p2,String name3,int p3,String name4,int p4,String name5,int p5) {
		this.name1=name1;
		this.p1=p1;
	    this.name2=name2;
	    this.p2=p2;
	    this.name3=name3;
	    this.p3=p3;
	    this.name4=name4;
	    this.p4=p4;
	    this.name5=name5;
	    this.p5=p5;
	    
	
	}
	public void displayMenu() {
		System.out.println(name1+" 1 :  "+p1);
		System.out.println(name2+" 2 :  "+p2);
		System.out.println(name3+" 3 :  "+p3);
		System.out.println(name4+" 4  : "+p4);
		System.out.println(name5+" 5 : "+p5);
		
	}
	 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("========= Menu ========");
		Online obj=new Online("prawns Biryani",399,"Chiken biryani",199,"Fish Biryani",499,"Haleem",200,"Mutton Biryani",250);
		obj.displayMenu();
		System.out.println();
		Scanner sc=new Scanner(System.in);
		System.out.println("Choose Item (1 to 5) :");
		int c=sc.nextInt();
		System.out.println("Quantity of Item :");
		int q=sc.nextInt();
		obj.cbill(c,q);
		obj.print();
		
		

	}

}
