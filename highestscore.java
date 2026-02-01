package capg;

public class highestscore {
	public static void main(String[] args) {
		int score1 = 10 , score2 = 20 , score3 = 30;
		String ans = score1>score2?(score1>score3?"score1":"score3"):score2>score3?"score2":"score3";
		System.out.println(ans);
	}
}
