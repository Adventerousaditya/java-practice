package capg;
class Fruit{
	void a(){
		System.out.println("Fruit");
	}
}
class Apple extends Fruit{
	void a(){
		System.out.println("apple Fruit");
	}
}
public class Overriding2{
	public static void main(String [] args) {
		Fruit a = new Fruit();
		a.a();
		
		Apple b = new Apple();
		b.a();
	}
}
