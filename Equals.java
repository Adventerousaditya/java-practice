package capg;
class Book{
	@Override
	public String toString() {
		return "Book [price=" + price + "]";
	}
	double price;
	Book(double price){
		this.price = price;
	}
	@Override
	public boolean equals(Object o) {
		Book b = (Book)o;
		return this.price == b.price;
	}
}
public class Equals {
	public static void main(String[] args) {
		Book b1 = new Book(10);
		Book b2 = new Book(10);
		System.out.println(b1==b2); // false because b1 and b2 points to diff obj toString not over rided
		System.out.println(b1.equals(b2));
		
		Book b3 = b1;
		System.out.println(b1==b3);// true because points to same object
		System.out.println(b1.equals(b3));
		
	}
}
