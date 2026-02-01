package capg;

public class pattern {
	public static void main(String[] args) {
		for(int i=0 ; i<10 ; i++) {
			if(i==9) {
				for(int j=0 ;j<10 ; j++) {
					System.out.print("* ");
				}
			}
			System.out.println("*");
		}
		for(int i=0 ; i<10 ; i++) {
			for(int j=0 ; j<10 ; j++) {
				if(i==j || j==10-i-1) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println("");
		}
		
	}
}