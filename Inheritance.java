package capg;
class Planet{
	static String planet = "Earth";
	int a = 10;
	static void walk() {
		System.out.println(planet + " is walking");
	}
}
public class Inheritance extends Planet{
	void moon() {
		System.out.println(planet);
		System.out.println(a);
		walk();
	}
	int ans = 10;
	public static void main(String[] args) {
		Inheritance a = new Inheritance();
		a.moon();
	}
}
