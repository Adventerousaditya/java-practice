package capg;

public class WhileLoop {
	public static void main(String[] args) {
		int n=1;
		while(n<=10) {
			System.out.println(n);
			n++;
		}
		
		
		int no = 623;
		int a=0;
		while(no>0) {
			a=no%10;
			no/=10;
		}
		System.out.print(a);
	}
}
