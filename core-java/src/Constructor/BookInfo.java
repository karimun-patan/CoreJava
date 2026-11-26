package Constructor;

public class BookInfo {
	
	int bookId;
	String title;
	String Author;
	int price;
	
	BookInfo(){
		bookId=101;
		title="Java Programming";
		Author="James Gosling";
		price=650;
	
	}
	void display() {
		System.out.println("Book Id:"+bookId);
		System.out.println("Title:"+title);
		System.out.println("Author:"+Author);
		System.out.println("price:"+price);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BookInfo obj=new BookInfo();
		obj.display();
		

	}

}
