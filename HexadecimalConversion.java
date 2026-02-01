package capg;

import java.util.Scanner;

public class HexadecimalConversion {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		String ans = "";
		char [] arr = {'0' , '1' , '2' , '3' , '4' , '5' , '6' , '7' , '8' , '9' , 'A' , 'B' , 'C' , 'D' , 'E' , 'F' };
		while(num!=0) {
			ans = arr[num%16]+ ans;
			num/=16;
		}
		System.out.println(ans);
	}
}
