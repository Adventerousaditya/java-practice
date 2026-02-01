package capg;

public class TypeConversion {
	public static void main(String [] args) {
		double a = 0111111110;
		byte b = (byte)a;
		
		System.out.println(b +"    "+ (double)b);
	}
}
