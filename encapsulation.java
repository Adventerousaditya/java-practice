package capg;
class Atm{
	double money;
	void set_money(int money) {
		this.money = money;
	}
	double get_money() {
		return this.money;
	}
}
public class encapsulation {
	
	public static void main(String [] args) {
		Atm a = new Atm();
		a.set_money(20);
		System.out.print(a.get_money());
	}
}
