package Methods;

import java.util.Random;
import java.util.Scanner;

public class Rockps {
	
	static int cs;
	static int us;
	static int tie;
	
	
	public  void gameStart() {
		Scanner sc=new Scanner(System.in);
		Random rd=new Random();
		String arr[]= {"r","p","s"};
		
		//user input
		System.out.println("enter user input :");
		int ui=sc.nextInt();
		while(ui<0 || ui>=3) {
			System.out.println("Ivalid input  Enter valid choice :");
			ui=sc.nextInt();
		}
		String uic=arr[ui];
		System.out.println("user choice :"+uic);
		int cmc=rd.nextInt(3);
		String cm=arr[cmc];
		System.out.println("Cmputer choice :"+cm);
		
		if(uic.equals("s")&&cm.equals("p") || uic.equals("r") && cm.equals("s") || uic.equals("p") && cm.equals("r")) {
			System.out.println("user win");
			us++;
		}else if(uic.equals(cm)) {
			System.out.println("tie");
			tie++;
		}else {
			System.out.println("computer win");
		}
		
		
	}
	
	public  void score() {
		System.out.println("Computer score :"+cs);
		System.out.println("user score :"+us);
		System.out.println("tie :"+tie);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		Rockps obj=new Rockps();
		System.out.println("1.start game\n2.checkscore \n3.exit");
		boolean start=true;
		while(start) {
			System.out.println("enter choice :");
			int choice=sc.nextInt();
			
		
		switch(choice) {
		default:
			System.out.println("Invalid choice ! plz choose valid choice");
		    break;
		case 1:
			obj.gameStart();
			break;
		case 2:
			obj.score();
			break;
		case 3:
			System.out.println("{exit} come again and play");
			return;
		
		}

		}

		
		sc.close();

	}


}
