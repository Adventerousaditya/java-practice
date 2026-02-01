package capg;

class Phone {
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	public int getRom() {
		return rom;
	}
	public void setRom(int rom) {
		this.rom = rom;
	}
	@Override
	public String toString() {
		return "Phone [ram=" + ram + ", rom=" + rom + "]";
	}
	private int ram , rom;
	Phone(int ram , int rom){
			this.ram = ram;
			this.rom = rom;
	}
	
}
public class Driver2{
	public static void main(String[] args) {
		Phone p1 = new Phone(8 , 512);
		Phone p2 = new Phone(16 , 512);
		System.out.println(p1.toString());
		System.out.println(p2.toString());
	}
}