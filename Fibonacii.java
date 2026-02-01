package capg;

public class Fibonacii {
	public static void main(String [] args) {
		int a=0 , b=1 , c;
		System.out.println(a);
		for(int i=0 ; i<10 ; i++) {
			System.out.println(b);
			c=a;
			a=b;
			b= c+a;
		}
		}
}
