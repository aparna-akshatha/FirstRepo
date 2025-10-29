package practiseProgramsForInterviews;

public class ReverseGivenString {

	public static void main(String[] args) {
		String s = "APARNA IS MY NAME";
				
		StringBuilder sb = new StringBuilder(s);
		StringBuilder rev = sb.reverse();
		System.out.println(rev);
	}
}
