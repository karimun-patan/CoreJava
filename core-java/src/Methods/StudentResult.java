package Methods;

import java.util.Scanner;

public class StudentResult {
	
	
	public void acceptMarks(int arr[]) {
		System.out.println("Accept marks successfully");
	}
	
	public int calculateTotal(int arr[]) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
			
		}
		return sum;
	}
	
	public int calculateAverage(int arr[]) {
		int avg=calculateTotal(arr)/arr.length;
		return avg;
	}
	
	public char findGrade(int avgmarks) {
		char ch;
		if(avgmarks>=80 &&avgmarks<=100) {
			ch='A';
		}else if(avgmarks>=60 && avgmarks<=79){
			ch='B';
			
		}else if(avgmarks>=40 && avgmarks<=59) {
			ch='C';
		}
		else {
			ch='F';
		}
		return ch;
	}
	
	public void display(int arr[]) {
		System.out.println("Total marks:"+calculateTotal(arr));
		int avgres=calculateAverage(arr);
		System.out.println("Average Marks:"+calculateAverage(arr));
		char grade=findGrade(avgres);
		System.out.println("grade:"+grade);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] a=new int[5];
		System.out.println("Enter marks:");
		for(int i=0;i<5;i++) {
		   a[i]=sc.nextInt();
		}
		
		
		StudentResult obj=new StudentResult();
		obj.display(a);

	}

}
