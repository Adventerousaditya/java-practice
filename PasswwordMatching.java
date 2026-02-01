package capg;

public class PasswwordMatching {
	public static void main(String[] args) {
		String user = "Aditya";
		String  Pass = "yadav";
		String enteredUser = "Aditya";
		String enteredPass = "yadav";
		if (user == enteredUser && Pass == enteredPass) {
			System.out.println("Authenticated successfully");
		}else {
			System.out.println("Login Error");
		}
		// wap a prog that a no is divisible both by 5 and 3 or only 5 or only 3
		
		int test = 6;
		if(test%5 ==0) {
			if(test%3 == 0) {
				System.out.print("div by both");
			}
			else {
				System.out.print("div by 5");
			}
		}else if(test%3==0){
			System.out.print("Div by 3");
		}
	}
}
