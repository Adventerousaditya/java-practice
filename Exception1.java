package capg;

public class Exception1 {
	public static void main(String[] args) {
		int a = 10;
		int b = 0;
		try {
			System.out.println("hello");
			int c = a/b;
			System.out.print("Demo");
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
	}
}
