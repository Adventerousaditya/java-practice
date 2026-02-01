package capg;

public class Array {
	static void ar(int [] array) {
		for (int i=0 ; i<array.length ; i++) {
			System.out.println(array[i]);
		}
	}
	
	
	
	public static void main(String[] args) {
		int a=11;
		String s="" , ans = "";
		while(a!=0) {
			s+=a%2;
			a/=2;
		}
		for(int i=s.length()-1 ; i>=0 ; i--) {
			ans+=s.charAt(i);
		}
		System.out.print(ans);
	}
}
